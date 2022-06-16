package com.miui.hades.generate

import java.io.File
import java.nio.file.Paths

interface JavaFileProducer {
    val packageName: String
    val simpleName: String
    val content: String
}

fun JavaFileProducer.getPackageDir(sourceRoot: File): File {
    return Paths.get(sourceRoot.canonicalPath, *packageName.split('.').toTypedArray()).toFile()
}

fun JavaFileProducer.getJavaFile(sourceRoot: File): File {
    return File(getPackageDir(sourceRoot), "$simpleName.java")
}