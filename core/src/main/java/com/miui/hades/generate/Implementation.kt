package com.miui.hades.generate

import java.lang.reflect.Modifier

class Implementation(
    private val modifiers: Int,
    private val packageName: String,
    private val simpleName: String,
    private val exposedClassName: String,
    private val interfaceClassName: String,
    methodHeaders: List<MethodHeader>,
) {
    private val methods = mutableListOf<JavaFileFragment>()

    private val instance = "instance"

    private val constructorFragment: JavaFileFragment

    init {
        for (method in methodHeaders) {
            val caller: String = if (method.isStatic()) {
                exposedClassName
            } else {
                instance
            }
            methods.add(DelegateMethod(method, caller))
        }
        constructorFragment = Constructor(simpleName, exposedClassName)
    }

    private fun modifierListString(): String {
        return Modifier.toString(Modifier.classModifiers() and modifiers)
    }

    fun toJava(): String {
        return """
package ${packageName};

@Expose("$exposedClassName")
${modifierListString()} class $simpleName implements $interfaceClassName {

${methods.joinToString(separator = "\n", transform = JavaFileFragment::toJava)}

${constructorFragment.toJava()}

}"""
    }
}