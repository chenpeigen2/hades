package com.miui.hades.jvm

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import java.lang.reflect.Modifier

class AsmParserImplTest {
    @Test
    fun testParseClass() {
        val classInfo = Parser.parseClass(javaClass.getResourceAsStream("ContextImpl.class"))
        val expected = ClassInfo(
            "com/miui/hades/jvm/ContextImpl",
            Modifier.PUBLIC or Modifier.ABSTRACT or Modifier.INTERFACE,
            listOf(
                AnnotationInfo(
                    "Lcom/miui/hades/annotation/Expose;",
                    mapOf("value" to "android.app.ContextImpl"),
                    false
                ),
            ),
            false,
            null,
            listOf(
                MethodInfo(
                    "getCallingPackage",
                    "()Ljava/lang/String;",
                    Modifier.PUBLIC or Modifier.ABSTRACT,
                    emptyList(),
                    emptyList()
                ),
                MethodInfo(
                    "createSystemUiContext",
                    "(Lcom/miui/hades/jvm/ContextImpl;I)Lcom/miui/hades/jvm/ContextImpl;",
                    Modifier.PUBLIC or Modifier.STATIC,
                    emptyList(),
                    listOf(
                        LocalVariableInfo(0, "systemContext", "Lcom/miui/hades/jvm/ContextImpl;"),
                        LocalVariableInfo(1, "displayId", "I")
                    )
                ),
                MethodInfo(
                    "<clinit>",
                    "()V",
                    Modifier.STATIC,
                    emptyList(),
                    emptyList()
                )
            )
        )
        Assertions.assertEquals(expected, classInfo)
    }
}