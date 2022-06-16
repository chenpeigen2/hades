package com.miui.hades.jvm

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import java.lang.reflect.Modifier

class AsmParserImplTest {
    @Test
    fun testParseClass() {
        val classInfo = javaClass.getResourceAsStream("ContextImpl.class")?.let { Parser.parseClass(it) }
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
            null,
            null,
            "java/lang/Object",
            listOf(),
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
                )
            )
        )
        Assertions.assertEquals(classInfo.toString(), expected.toString())
    }
}