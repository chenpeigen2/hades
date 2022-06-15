package com.miui.hades.generate

import java.lang.reflect.Modifier

class Interface(
    private val modifier: Int,
    private val packageName: String,
    private val simpleName: String,
    private val exposedClassName: String,
    implClassName: String,
    methodHeaders: List<MethodHeader>,
) {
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

    private fun modifierList(access: Int): String {
        return Modifier.toString(Modifier.classModifiers() and access)
    }

    fun toJava(): String {
        return """
package ${packageName};

@Expose("$exposedClassName")
${modifierList(modifier)} interface $simpleName {

${methods.joinToString(separator = "\n", transform = JavaFileFragment::toJava)}

}"""
    }
}