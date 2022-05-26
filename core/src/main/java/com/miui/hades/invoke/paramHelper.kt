package com.miui.hades.invoke

import com.miui.hades.jvm.LocalVariableInfo
import com.miui.hades.jvm.MethodInfo
import org.objectweb.asm.Type

fun MethodInfo.guessParameters(): List<ParameterInfo> {
    val type = Type.getType(descriptor)
    val parameterTypes = type.argumentTypes

    if (localVariables != null) {
        return parseNamesFromLocalVariables(localVariables, parameterTypes)
    } else {
        throw IllegalStateException("no local variables found in method: ${this.name}-${this.descriptor}")
    }
}

private fun parseNamesFromLocalVariables(localVariables: List<LocalVariableInfo>, parameterTypes: Array<Type>)
        : List<ParameterInfo> {
    if (parameterTypes.isEmpty()) {
        return emptyList()
    }

    var index = 0
    val parameters = mutableListOf<ParameterInfo>()

    for (variable in localVariables) {
        if (variable.name == "this")
            continue

        if (index >= parameterTypes.size)
            break

        if (variable.desc != parameterTypes[index].descriptor)
            throw IllegalStateException("variable type not match, expect ${parameterTypes[index].descriptor}")

        parameters.add(ParameterInfo(variable.name, Type.getType(variable.desc).className))
        index++
    }

    if (parameters.size != parameterTypes.size) {
        throw IllegalStateException(
                "local variables(${localVariables.map(LocalVariableInfo::getDesc).joinToString()}) not match" +
                        " parameter types(${parameterTypes.map(Type::getDescriptor).joinToString()})")
    }

    return parameters
}