package com.miui.hades.expose

import com.miui.hades.jvm.MethodInfo

class ConstructorParser(private val classHeader: ClassHeader, private val methodInfo: MethodInfo) {
    fun parse(): ConstructorDef {
        FactoryMethodParserHelper.verifyAccessAndReturnType(classHeader, methodInfo)
        return ConstructorDef(methodInfo.name, methodInfo.parameterTypes)
    }
}