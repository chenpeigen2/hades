package com.miui.hades.utils

interface Diagnose {
    fun info(msg: String)
    fun warning(msg: String)
    fun error(msg: String)
    fun fatal(msg: String)
}