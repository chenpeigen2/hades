package com.miui.hades.generate

import org.junit.jupiter.api.Test

import org.junit.jupiter.api.Assertions.*
import java.lang.reflect.Modifier

internal class MethodHeaderTest {

    @Test
    fun `static void (int)`() {
        val header = MethodHeader(listOf(Modifier.STATIC), "sample", Void.TYPE, listOf(Int::class.java))
        assertEquals("static void sample(int param_0)", header.toJava())
    }
}