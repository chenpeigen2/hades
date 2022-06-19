package com.miui.hades.expose

import com.miui.hades.jvm.MethodInfo

class BoxingMethodParser(private val classHeader: ClassHeader, private val methodInfo: MethodInfo) {
    fun parse(): BoxingMethodDef {
        FactoryMethodParserHelper.verifyAccessAndReturnType(classHeader, methodInfo)
        if (methodInfo.parameterTypes.isEmpty() || methodInfo.parameterTypes.size > 1) {
            throw ParseException("single parameter expected, to be used as linked object.")
        }

        val parameter = methodInfo.parameterTypes.single()

        if (parameter.className != classHeader.hiddenClass.className && parameter.className != Object::class.java.name) {
            throw ParseException("only ${classHeader.hiddenClass.className} or Object is supported.")
        }

        return BoxingMethodDef(methodInfo.name, parameter)
    }
}