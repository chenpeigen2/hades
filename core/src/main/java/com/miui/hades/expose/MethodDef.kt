package com.miui.hades.expose

import com.miui.hades.jvm.TypeId

class MethodDef(
    val name: String,
    val isStatic: Boolean,
    val parameters: List<TypeId>,
    val returnType: TypeId,
)