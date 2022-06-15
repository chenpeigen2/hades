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
        val classModifiers = listOf(Modifier.PUBLIC, Modifier.SYNCHRONIZED, Modifier.STATIC)
        val methodModifiers = listOf(Modifier.PUBLIC, Modifier.STATIC)
        val staticMethod = MethodHeader(
            methodModifiers, "add", TypeId.INT,
            Parameter.generate(listOf(TypeId.INT, TypeId.fromClass(String::class.java)))
        )
        val emptyMethod =
            MethodHeader(Arrays.asList(Modifier.PUBLIC), "plus", TypeId.INT, ArrayList())
        val voidMethod = MethodHeader(
            listOf(Modifier.PUBLIC), "voidFun", TypeId.VOID,
            Parameter.generate(listOf(TypeId.fromClass(File::class.java), TypeId.DOUBLE))
        )
        val anInterface = Interface(
            classModifiers, "org.example", "Test", "com.android.Activity", "TestImpl",
            Arrays.asList(staticMethod, emptyMethod, voidMethod)
        ).toJava()

        val expected = """package org.example;

@Expose("com.android.Activity")
public static interface Test {

	public static int add(int param_0, java.lang.String param_1){
	    TestImpl.add(param_0, param_1);
	}

	public int plus();

	public void voidFun(java.io.File param_0, double param_1);
}"""
        val expectedTokens = StringTokenizer(expected)
        val actualTokens = StringTokenizer(anInterface)
        assertEquals(expectedTokens.toList().joinToString(" "), actualTokens.toList().joinToString(" "))
    }
}