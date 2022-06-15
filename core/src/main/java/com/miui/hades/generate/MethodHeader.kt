package com.miui.hades.generate

import com.miui.hades.jvm.TypeId
import java.lang.reflect.Modifier

class MethodHeader(
    val modifiers: List<Int>,
    val name: String,
    val returnType: TypeId,
    val parameters: List<Parameter>,
) {
    private fun modifierList(): String {
        return modifiers
            .map { Modifier.toString(it) }
            .filter { it.isNotEmpty() }
            .joinToString(" ")
    }

    fun isStatic(): Boolean {
        return modifiers.contains(Modifier.STATIC)
    }

    fun toJava(): String {
        return "${modifierList()} ${returnType.className} $name(${parameters.joinToString(", ", transform = Parameter::toJava)})"
    }
}