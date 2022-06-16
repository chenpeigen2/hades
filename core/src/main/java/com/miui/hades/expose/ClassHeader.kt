package com.miui.hades.expose

import com.miui.hades.jvm.TypeId

class ClassHeader(
    val access: Int,
    val name: String,
    val packageName: String,
    val hiddenClass: TypeId,
) {
    val fullName = "$packageName.$name"
}