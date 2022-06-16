package com.miui.hades.expose

class ClassDef(
    val header: ClassHeader,
    val linkers: List<LinkerDef>,
    val constructors: List<ConstructorDef>,
    val methods: List<MethodDef>,
    val fields: List<FieldDef>,
)