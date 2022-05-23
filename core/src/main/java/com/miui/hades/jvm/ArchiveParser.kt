package com.miui.hades.jvm

import java.io.File

interface ArchiveParser {
    fun parse(archiveFile: File): ArchiveInfo
}