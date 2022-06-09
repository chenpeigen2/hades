package com.miui.hades.expose

import com.miui.hades.jvm.ContextImpl
import com.miui.hades.jvm.Parser
import com.miui.hades.jvm.TypeId
import com.miui.hades.utils.RecordingDiagnose
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

internal class ClassInfoLiteParserTest {

    @Test
    fun parseHiddenClasses() {
        val classInfo = Parser.parseClass(ContextImpl::class.java.getResourceAsStream("ContextImpl.class"))
        val info = ClassInfoLiteParser.parseHiddenClass(classInfo, RecordingDiagnose())
        Assertions.assertEquals(
            ClassInfoLite(
                TypeId.fromClass(ContextImpl::class.java),
                TypeId.fromClassName("android.app.ContextImpl")
            ),
            info
        )
    }
}