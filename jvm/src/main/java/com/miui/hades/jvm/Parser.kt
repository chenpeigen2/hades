package com.miui.hades.jvm

import java.io.File
import java.io.InputStream

object Parser : BytecodeParser {
    private lateinit var defaultParser: BytecodeParser

    init {
        useAsmParser()
    }

    fun setDefault(parser: BytecodeParser) {
        defaultParser = parser
    }

    override fun parse(archiveFile: File): ArchiveInfo {
        return defaultParser.parse(archiveFile)
    }

    override fun parseClass(input: InputStream): ClassInfo {
        return defaultParser.parseClass(input)
    }
}