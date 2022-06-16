package com.miui.hades.expose

import com.miui.hades.jvm.ClassInfo
import com.miui.hades.utils.Diagnose

object ClassDefParser {
    fun parse(classInfo: ClassInfo, diagnose: Diagnose): ClassDef {
        val headerParser = ClassHeaderParser(classInfo, diagnose)
        return ClassDef(headerParser.parse())
    }
}