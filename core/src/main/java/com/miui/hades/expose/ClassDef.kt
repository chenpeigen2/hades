package com.miui.hades.expose

class ClassDef(
    val header: ClassHeader,
    val boxingMethod: BoxingMethodDef?,
    val unboxingMethod: UnboxingMethodDef?,
    val constructors: List<ConstructorDef>,
    val methods: List<MethodDef>,
    val fields: List<FieldDef>,
)