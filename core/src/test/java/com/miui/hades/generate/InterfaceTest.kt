package com.miui.hades.generate

import com.miui.hades.jvm.TypeId
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertIterableEquals
import org.junit.jupiter.api.Test
import java.io.File
import java.lang.reflect.Modifier
import java.util.*

class InterfaceTest {
    @Test
    fun baseInterfaceTest() {
        val classModifier = Modifier.PUBLIC or Modifier.SYNCHRONIZED or Modifier.STATIC
        val methodModifier = Modifier.PUBLIC or Modifier.STATIC
        val staticMethod = MethodHeader(
            methodModifier, TypeId.INT, "add",
            Parameter.generate(listOf(TypeId.INT, TypeId.fromClass(String::class.java)))
        )
        val emptyMethod =
            MethodHeader(Modifier.PUBLIC, TypeId.INT, "plus", ArrayList())
        val voidMethod = MethodHeader(
            Modifier.PUBLIC, TypeId.VOID, "voidFun",
            Parameter.generate(listOf(TypeId.fromClass(File::class.java), TypeId.DOUBLE))
        )
        val anInterface = Interface(
            classModifier, "org.example", "Test", "com.android.Activity", "TestImpl",
            listOf(staticMethod, emptyMethod, voidMethod)
        ).toJava()
        val expected = """package org.example;

import com.miui.hades.annotation.Expose;

@Expose("com.android.Activity")
public static interface Test {

	public static int add(int param_0, java.lang.String param_1) {
	   return TestImpl.add(param_0, param_1);
	}

	public int plus();

	public void voidFun(java.io.File param_0, double param_1);
}"""
        val expectedTokens = StringTokenizer(expected)
        val actualTokens = StringTokenizer(anInterface)
        assertEquals(expectedTokens.toList().joinToString(" "), actualTokens.toList().joinToString(" "))
    }
}