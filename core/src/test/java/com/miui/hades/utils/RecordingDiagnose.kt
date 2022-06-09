package com.miui.hades.utils

class RecordingDiagnose : Diagnose {
    var info = mutableListOf<String>()
    var warning = mutableListOf<String>()
    var error = mutableListOf<String>()
    var fatal = mutableListOf<String>()

    override fun info(msg: String) {
        info.add(msg)
    }

    override fun warning(msg: String) {
        warning.add(msg)
    }

    override fun error(msg: String) {
        error.add(msg)
    }

    override fun fatal(msg: String) {
        fatal.add(msg)
    }
}