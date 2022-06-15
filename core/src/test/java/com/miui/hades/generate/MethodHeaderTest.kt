package com.miui.hades.generate

import com.miui.hades.jvm.TypeId
import org.junit.jupiter.api.Test

import org.junit.jupiter.api.Assertions.*
import java.lang.reflect.Modifier

internal class MethodHeaderTest {

    @Test
    fun `static void (int)`() {
        val header =
            MethodHeader(Modifier.STATIC, TypeId.VOID, "sample", Parameter.generate(listOf(TypeId.INT)))
        assertEquals("static void sample(int param_0)", header.toJava())
    }
}