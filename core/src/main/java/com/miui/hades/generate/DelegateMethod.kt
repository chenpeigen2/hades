package com.miui.hades.generate

class DelegateMethod(private val methodHeader: MethodHeader, private val receiver: String) : JavaFileFragment {

    /**
     * caller can be one of "ClassName" and "instanceName"
     * static method:
     *      ClassName.method(parameters)
     * void method:
     *      instanceName.method(parameters)
     */
    override fun toJava(): String {
        return """
    ${methodHeader.toJava()}{
        ${receiver}.${methodHeader.name}(${methodHeader.parameters.map(Parameter::name).joinToString(", ")});
    }
"""
    }
}