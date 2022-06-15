package com.miui.hades.generate

import com.miui.hades.jvm.TypeId
import java.lang.reflect.Modifier

class MethodHeader(
    private val modifier: Int,
    val returnType: TypeId,
    val name: String,
    val parameters: List<Parameter>,
) {
    private fun modifierListString(): String {
        return Modifier.toString(modifier)
    }

    fun isStatic(): Boolean {
        return modifier and Modifier.STATIC == Modifier.STATIC
    }

    fun toJava(): String {
        return "${modifierListString()} ${returnType.className} $name(${
            parameters.joinToString(
                ", ",
                transform = Parameter::toJava
            )
        })"
    }
}