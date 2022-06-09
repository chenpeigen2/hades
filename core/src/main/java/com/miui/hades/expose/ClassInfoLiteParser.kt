package com.miui.hades.expose

import com.miui.hades.annotation.Expose
import com.miui.hades.jvm.ArchiveInfo
import com.miui.hades.jvm.ClassInfo
import com.miui.hades.jvm.TypeId
import com.miui.hades.jvm.utils.Types
import com.miui.hades.utils.Diagnose

object ClassInfoLiteParser {

    fun parseHiddenClasses(archiveInfo: ArchiveInfo, diagnose: Diagnose): List<ClassInfoLite> {
        val classes = mutableListOf<ClassInfoLite>()
        var failed = false
        for (classInfo in archiveInfo.classes) {
            val hiddenClass = parseHiddenClass(classInfo, diagnose)
            if (hiddenClass != null) {
                classes.add(hiddenClass)
            } else {
                failed = true
            }
        }

        if (failed) {
            diagnose.fatal("parse hidden api failed.")
        }

        return classes
    }

    fun parseHiddenClass(classInfo: ClassInfo, diagnose: Diagnose): ClassInfoLite? {
        val annotations = classInfo.annotations.filter { it.descriptor == Types.getDescriptor(Expose::class.java) }
        if (annotations.size != 1) {
            diagnose.error("${classInfo.internalName} is not annotated correct, single @Expose expected.")
            return null
        }

        val expose = annotations.single()
        var hiddenClassName: String? = null
        for ((key, value) in expose.values) {
            if (key == "value") {
                if (value is String) {
                    hiddenClassName = value
                } else {
                    diagnose.error("only string is supported for @Expose.value, value's type is ${value?.javaClass}")
                }
            } else {
                diagnose.error("unsupported parameter found for @Expose: $key")
            }
        }

        if (hiddenClassName == null) {
            diagnose.error("@Expose.value is not defined in ${classInfo.internalName}")
        }

        return ClassInfoLite(TypeId.fromClassName(classInfo.internalName), TypeId.fromClassName(hiddenClassName))
    }
}