package com.miui.hades.utils

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import java.io.StringWriter

class SimpleIndentWriterTest {
    @Test
    fun testWrite() {
        val out = StringWriter()
        val indentWriter = SimpleIndentWriter(out)

        indentWriter.writeLine(
            """
               public void foo() {
                   throw new RuntimeException();
               }"""
        )
        val expect = """
public void foo() {
    throw new RuntimeException();
}
"""
        assertEquals(expect, out.toString())
    }

    @Test
    fun testMultipleWrite() {
        val out = StringWriter()
        val indentWriter = SimpleIndentWriter(out)
        indentWriter.writeLine("class Sample {")

        indentWriter.writeLine(
            """public void foo() {
                   throw new RuntimeException();
               }"""
        )
        indentWriter.writeLine("}")

        val expect = """
class Sample {
    public void foo() {
        throw new RuntimeException();
    }
}
""".trimStart()
        assertEquals(expect, out.toString())
    }
}