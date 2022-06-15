package com.miui.hades.generate

import com.miui.hades.jvm.TypeId

class DelegateMethod(private val methodHeader: MethodHeader, private val receiver: String) : JavaFileFragment {

    /**
     * receiver can be one of "ClassName" and "instanceName"
     * static method:
     *      [return ]ClassName.method(parameters);
     * instance method:
     *      [return ]instanceName.method(parameters);
     */
    override fun toJava(): String {
        return """
    ${methodHeader.toJava()} {
        ${formatReturn("${receiver}.${methodHeader.name}(${methodHeader.parameters.map(Parameter::name).joinToString(", ")})")};
    }
"""
    }

    private fun formatReturn(statement: String): String {
        if (methodHeader.returnType == TypeId.VOID) {
            return statement
        } else {
            return "return $statement"
        }
    }
}