package com.miui.hades.jvm

import org.objectweb.asm.ClassReader
import org.objectweb.asm.Opcodes
import org.objectweb.asm.tree.AnnotationNode
import org.objectweb.asm.tree.ClassNode
import org.objectweb.asm.tree.MethodNode
import java.io.File
import java.io.InputStream
import java.util.jar.JarEntry
import java.util.jar.JarFile

fun useAsmParser() {
    Parser.setDefault(AsmParserImpl())
}

private class AsmParserImpl : BytecodeParser {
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

    override fun parseClass(input: InputStream): ClassInfo {
        val reader = ClassReader(input)
        val node = ClassNode(Opcodes.ASM9)
        reader.accept(node, 0)
        return parseClass(node)
    }

    private fun parseClass(jarFile: JarFile, classEntry: JarEntry): ClassInfo {
        jarFile.getInputStream(classEntry).use {
            return parseClass(it)
        }
    }

    private fun parseClass(node: ClassNode): ClassInfo {
        val annotations = mutableListOf<AnnotationInfo>()
        val methods = mutableListOf<MethodInfo>()

        node.invisibleAnnotations?.forEach { annotation ->
            annotations.add(parseClassAnnotation(annotation, false))
        }

        node.visibleAnnotations?.forEach { annotation ->
            annotations.add(parseClassAnnotation(annotation, true))
        }

        node.methods?.forEach { method ->
            methods.add(parseClassMethod(method))
        }

        return ClassInfo(
            node.name,
            node.access,
            annotations,
            node.nestHostClass,
            node.outerClass,
            node.superName,
            node.interfaces,
            node.signature,
            methods
        )
    }

    private fun parseClassAnnotation(node: AnnotationNode, visible: Boolean): AnnotationInfo {
        val values = mutableMapOf<String, Any>()
        val rawValues = node.values ?: emptyList()
        for (i in rawValues.indices.step(2)) {
            values[node.values[i] as String] = node.values[i + 1]
        }
        return AnnotationInfo(node.desc, values, visible)
    }

    private fun parseClassMethod(node: MethodNode): MethodInfo {
        // annotation
        val annotations = mutableListOf<AnnotationInfo>()
        node.invisibleAnnotations?.forEach { annotation ->
            annotations.add(parseClassAnnotation(annotation, false))
        }
        node.visibleAnnotations?.forEach { annotation ->
            annotations.add(parseClassAnnotation(annotation, true))
        }

        val localVariables = mutableListOf<LocalVariableInfo>()
        node.localVariables?.forEach {
            localVariables.add(LocalVariableInfo(it.index, it.name, it.desc))
        }
        return MethodInfo(node.name, node.desc, node.access, annotations, localVariables)
    }
}