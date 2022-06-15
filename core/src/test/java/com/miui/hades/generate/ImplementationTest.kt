package com.miui.hades.generate

import com.miui.hades.jvm.TypeId
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import java.io.File
import java.lang.reflect.Modifier
import java.util.*

class ImplementationTest {
    @Test
    fun baseImplementationTest() {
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
        val anImplementation = Implementation(
            classModifier, "org.example", "TestImpl", "com.android.Activity", "Test",
            listOf(staticMethod, emptyMethod, voidMethod)
        ).toJava()

        val expected = """package org.example;

@Expose("com.android.Activity")
public static class TestImpl implements Test {

public static int add(int param_0, java.lang.String param_1) {
    return com.android.Activity.add(param_0, param_1);
}

public int plus() {
    return instance.plus();
}

public void voidFun(java.io.File param_0, double param_1) {
    instance.voidFun(param_0, param_1);
}


private com.android.Activity instance;

public TestImpl(com.android.Activity instance) {
    this.instance = instance;
}

}"""
        val expectedTokens = StringTokenizer(expected)
        val actualTokens = StringTokenizer(anImplementation)
        Assertions.assertEquals(expectedTokens.toList().joinToString(" "), actualTokens.toList().joinToString(" "))
    }
}