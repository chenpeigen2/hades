package com.miui.hades.jvm.generate

import com.miui.hades.jvm.ClassInfo
import com.miui.hades.jvm.MethodInfo
import org.objectweb.asm.ClassWriter
import org.objectweb.asm.Opcodes
import org.objectweb.asm.tree.*
import java.io.File

object Generator {
    public fun generate(classInfo: ClassInfo, out: File) {
        val classWriter = ClassWriter(ClassWriter.COMPUTE_FRAMES)
        classInfo.toAsmNode().accept(classWriter)
        out.writeBytes(classWriter.toByteArray())
    }

    private fun ClassInfo.toAsmNode(): ClassNode {
        val classNode = ClassNode()
        classNode.version = Opcodes.V1_8
        classNode.access = access
        classNode.name = internalName
        classNode.signature = signature
        classNode.superName = "java/lang/Object"
        methods?.forEach {
            classNode.methods.add(it.toAsmNode())
        }
        return classNode
    }

    private fun MethodInfo.toAsmNode(): MethodNode {
        val node = MethodNode()
        node.name = name
        node.access = access
        node.desc = descriptor
        node.generateStubBody()
        return node
    }

    private fun MethodNode.generateStubBody() {
        instructions.add(TypeInsnNode(Opcodes.NEW, "java/lang/RuntimeException"))
        instructions.add(InsnNode(Opcodes.DUP))
        instructions.add(LdcInsnNode("stub"))
        instructions.add(
                MethodInsnNode(
                        Opcodes.INVOKESPECIAL,
                        "java/lang/RuntimeException",
                        "<init>",
                        "(Ljava/lang/String;)V",
                        false
                )
        )
        instructions.add(InsnNode(Opcodes.ATHROW))
    }
}