package com.miui.hades.jvm

import java.io.File
import java.io.InputStream

interface BytecodeParser {
    fun parse(archiveFile: File): ArchiveInfo
    fun parseClass(input: InputStream): ClassInfo
}