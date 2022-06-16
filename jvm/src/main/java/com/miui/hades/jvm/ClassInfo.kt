package com.miui.hades.jvm

class ClassInfo internal constructor(
    val internalName: String,
    val access: Int,
    val annotations: List<AnnotationInfo>,
    val nestedHostClass: String?,
    val outerClass: String?,
    val superClass: String,
    val interfaces: List<String>,
    val signature: String?,
    val methods: List<MethodInfo>
) {
    val packageName: String
        get() = internalName.substring(0, internalName.lastIndexOf('/'))
}