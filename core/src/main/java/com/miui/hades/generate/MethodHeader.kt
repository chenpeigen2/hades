package com.miui.hades.generate

import java.lang.reflect.Modifier

class MethodHeader(
    val modifiers: List<Int>,
    val name: String,
    private val returnType: Class<*>,
    private val parameterTypes: List<Class<*>>,
) {

    val parameterNames: MutableList<String> = mutableListOf()

    init {
        val prefix = "param_"
        for (i in parameterTypes.indices) {
            parameterNames.add(prefix + i)
        }
    }

    private fun parameterList(): String {
        val s = buildString {
            for (i in parameterTypes.indices) {
                append(parameterTypes[i].name, " ", parameterNames[i], ", ")
            }
        }
        return s.substringBeforeLast(",")
    }

    private fun modifierList(): String {
        return buildString {
            modifiers.forEach {
                val s = parseModifier(it)
                if (s.isNotEmpty()) {
                    append(s)
                    append(' ')
                }
            }
        }
    }

    fun isStatic(): Boolean {
        return modifiers.contains(Modifier.STATIC)
    }

    private fun parseModifier(access: Int): String {
        return Modifier.toString(Modifier.methodModifiers() and access)
    }

    fun toJava(): String {
        return "${modifierList()} $returnType $name(${parameterList()})"
    }
}