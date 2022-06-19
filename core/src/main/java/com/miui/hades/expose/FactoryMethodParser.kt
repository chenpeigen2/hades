package com.miui.hades.expose

import com.miui.hades.jvm.MethodInfo
import java.lang.reflect.Modifier

object FactoryMethodParserHelper {
    internal fun verifyAccessAndReturnType(classHeader: ClassHeader, methodInfo: MethodInfo) {
        if (!Modifier.isStatic(methodInfo.access)) {
            throw ParseException("Constructor/BoxingMethod(${methodInfo.descriptor}) should be static.")
        }

        if (methodInfo.returnType.className != classHeader.fullName) {
            throw ParseException("Constructor/BoxingMethod(${methodInfo.descriptor}) return type mismatch.")
        }
    }
}