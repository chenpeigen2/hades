package com.miui.hades

import com.miui.hades.annotation.Substitute
import com.miui.hades.jvm.ArchiveInfo
import com.miui.hades.jvm.ClassInfo
import org.objectweb.asm.Type

object SubstitutionProcessor {
    public fun consume(archive: ArchiveInfo): ArchiveInfo {
        val classes = mutableListOf<ClassInfo>()
        val packageSubstitutionSpecs = mutableListOf<SubstitutionSpec>()

        for (classInfo in archive.classes) {
            val substitution = parseSubstitutionSpec(classInfo)

            if (substitution == null) {
                classes.add(classInfo)
            } else if (substitution.targetType == Target.TYPE) {
                classes.add(classInfo.modifySimpleName(substitution.targetName))
            } else {
                packageSubstitutionSpecs.add(substitution)
                classes.add(classInfo)
            }
        }

        packageSubstitutionSpecs.sortByDescending(SubstitutionSpec::sourceName)
        classes.sortByDescending(ClassInfo::getInternalName)

        val apiClassesList = mutableListOf<ClassInfo>()
        var i = 0
        for (spec in packageSubstitutionSpecs) {
            while (i < classes.size) {
                val classInfo = classes[i]
                if (classInfo.internalName.startsWith(spec.sourceName) && classInfo.internalName[spec.sourceName.length] == '/') {
                    apiClassesList.add(classInfo.renameByPrefix(spec.sourceName, spec.targetName))
                } else {
                    break
                }
                i++
            }
        }

        if (i < classes.size) {
            throw IllegalStateException("class substitution failed: ${classes[i].internalName}")
        }

        return ArchiveInfo(apiClassesList)
    }

    private fun ClassInfo.renameByPrefix(source: String, target: String): ClassInfo {
        val newName = internalName.replaceRange(0, source.length, target)
        return rename(newName)
    }

    private fun ClassInfo.modifySimpleName(newSimpleName: String): ClassInfo {
        val newName = internalName.replaceAfterLast('/', newSimpleName, newSimpleName)
        return rename(newName)
    }

    private fun parseSubstitutionSpec(classInfo: ClassInfo): SubstitutionSpec? {
        for (annotation in classInfo.annotations) {
            if (annotation.descriptor == Type.getDescriptor(Substitute::class.java)) {
                var value = annotation.values["value"]
                        ?: throw IllegalArgumentException("no value specified by @Substitute in ${classInfo.internalName}")
                if (value !is String) {
                    throw IllegalArgumentException("@Substitute's value from ${classInfo.internalName} is not String")
                }

                value = value.replace('.', '/')
                if (!classInfo.isEnclosed && classInfo.simpleName == "package-info") {
                    return SubstitutionSpec(classInfo.packageName, value, Target.PACKAGE)
                } else {
                    return SubstitutionSpec(classInfo.simpleName, value, Target.TYPE)
                }
            }
        }
        return null
    }

    enum class Target { PACKAGE, TYPE }
    class SubstitutionSpec(val sourceName: String, val targetName: String, val targetType: Target)
}