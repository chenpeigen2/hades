package com.miui.hades.generate

import java.lang.reflect.Modifier

class Interface(
    private val modifier: Int,
    override val packageName: String,
    override val simpleName: String,
    private val exposedClassName: String,
    implClassName: String,
    methodHeaders: List<MethodHeader>,
) : JavaFileProducer {
    private val methods = mutableListOf<JavaFileFragment>()

    init {
        for (method in methodHeaders) {
            if (method.isStatic()) {
                methods.add(DelegateMethod(method, implClassName))
            } else {
                methods.add(AbstractMethod(method))
            }
        }
    }

    private fun modifierListString(): String {
        return Modifier.toString(Modifier.classModifiers() and modifier)
    }

    fun toJava(): String {
        return """
package ${packageName};

import com.miui.hades.annotation.Expose;

@Expose("$exposedClassName")
${modifierListString()} interface $simpleName {

${methods.joinToString(separator = "\n", transform = JavaFileFragment::toJava)}

}"""
    }

    override val content: String
        get() {
            return toJava()
        }
}