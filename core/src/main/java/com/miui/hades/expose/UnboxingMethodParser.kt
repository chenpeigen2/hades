package com.miui.hades.expose

import com.miui.hades.jvm.MethodInfo
import java.lang.reflect.Modifier

class UnboxingMethodParser(private val classHeader: ClassHeader, private val methodInfo: MethodInfo) {
    fun parse(): UnboxingMethodDef {
        if (Modifier.isStatic(methodInfo.access)) {
            throw ParseException("unboxing method should not be static.")
        }

        if (methodInfo.parameterTypes.isNotEmpty()) {
            throw ParseException("unboxing method should not have any parameters.")
        }

        if (methodInfo.returnType.className != classHeader.hiddenClass.className && methodInfo.returnType.className != Object::class.java.name) {
            throw ParseException("only ${classHeader.hiddenClass.className} or Object is supported.")
        }

        return UnboxingMethodDef(methodInfo.name, methodInfo.returnType)
    }
}