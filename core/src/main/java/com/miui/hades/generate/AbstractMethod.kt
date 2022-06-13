package com.miui.hades.generate

class AbstractMethod(private val methodHeader: MethodHeader) : JavaFileFragment {

    override fun toJava(): String {
        return "${methodHeader.toJava()};"
    }
}