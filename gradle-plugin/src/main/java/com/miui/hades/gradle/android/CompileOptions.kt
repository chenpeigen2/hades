package com.miui.hades.gradle.android

interface CompileOptions {
    fun compileSdk(level: Int)
    fun compilePreviewSdk(preview: String)
}

open class CompileOptionsImpl : CompileOptions {
    private var _sdk = ""
    val sdk: String
        get() = _sdk

    override fun compileSdk(level: Int) {
        _sdk = level.toString()
    }

    override fun compilePreviewSdk(preview: String) {
        _sdk = preview
    }
}