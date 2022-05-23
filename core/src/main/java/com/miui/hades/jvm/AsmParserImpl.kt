package com.miui.hades.jvm

import org.objectweb.asm.ClassReader
import org.objectweb.asm.Opcodes
import org.objectweb.asm.tree.AnnotationNode
import org.objectweb.asm.tree.ClassNode
import java.io.File
import java.util.jar.JarEntry
import java.util.jar.JarFile

fun useAsmParser() {
    Parser.setDefault(AsmParserImpl())
}

private class AsmParserImpl : ArchiveParser {
    override fun parse(archiveFile: File): ArchiveInfo {
        require(archiveFile.exists()) { "jar file do not exist" }

        JarFile(archiveFile).use { jar ->
            val classes = mutableListOf<ClassInfo>()
            for (entry in jar.entries()) {
                if (!entry.isDirectory && entry.name.endsWith(".class")) {
                    val classInfo = parseClass(jar, entry)
                    classes.add(classInfo)
                }
            }
            return ArchiveInfo(archiveFile, classes)
        }
    }

    private fun parseClass(jarFile: JarFile, classEntry: JarEntry): ClassInfo {
        jarFile.getInputStream(classEntry).use {
            val reader = ClassReader(it)
            val node = ClassNode(Opcodes.ASM9)
            reader.accept(node, 0)
            return parseClass(node)
        }
    }

    private fun parseClass(node: ClassNode): ClassInfo {
        val annotations = mutableListOf<AnnotationInfo>()

        node.invisibleAnnotations?.forEach { annotation ->
            annotations.add(parseClassAnnotation(annotation, false))
        }

        node.visibleAnnotations?.forEach { annotation ->
            annotations.add(parseClassAnnotation(annotation, true))
        }

        return ClassInfo(node.name, annotations, node.nestHostClass != null || node.outerClass != null)
    }

    private fun parseClassAnnotation(node: AnnotationNode, visible: Boolean): AnnotationInfo {
        val values = mutableMapOf<String, Any>()
        val rawValues = node.values ?: emptyList()
        for (i in rawValues.indices.step(2)) {
            values[node.values[i] as String] = node.values[i + 1]
        }
        return AnnotationInfo(node.desc, values, visible)
    }
}