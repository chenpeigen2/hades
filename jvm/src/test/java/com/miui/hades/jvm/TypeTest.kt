package com.miui.hades.jvm

import com.miui.hades.jvm.utils.Types
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import org.objectweb.asm.Type

class TypeTest {

    @Test
    fun testGetDescriptor() {
        Assertions.assertEquals(Types.getDescriptor(String::class.java), "Ljava/lang/String;")
    }

    @Test
    fun testGetType() {
        Assertions.assertEquals(TypeId.fromClass(String::class.java), TypeId(Type.getType("Ljava/lang/String;")))
    }

    @Test
    fun testTypePackage() {
        Assertions.assertEquals(TypeId.fromClass(String::class.java).packageName, "java.lang")
    }

    @Test
    fun testTypeClassName() {
        Assertions.assertEquals(TypeId.fromClass(String::class.java).className, "java.lang.String")
    }

    @Test
    fun testTypeInternalName() {
        Assertions.assertEquals(TypeId.fromClass(String::class.java).internalName, "java/lang/String")
    }

    @Test
    fun testTypeDescriptor() {
        Assertions.assertEquals(TypeId.fromClass(String::class.java).descriptor, "Ljava/lang/String;")
    }
}