package com.miui.hades.expose

import com.miui.hades.jvm.TypeId

class FieldDef(
    val name: String,
    val type: TypeId,
    val getter: String?,
    val setter: String?,
)