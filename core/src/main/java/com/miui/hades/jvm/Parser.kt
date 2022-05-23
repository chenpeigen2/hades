package com.miui.hades.jvm

import java.io.File

object Parser : ArchiveParser {
    private lateinit var defaultParser: ArchiveParser

    init {
        useAsmParser()
    }

    fun setDefault(parser: ArchiveParser) {
        defaultParser = parser
    }

    override fun parse(archiveFile: File): ArchiveInfo {
        return defaultParser.parse(archiveFile)
    }
}