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

    override fun toString(): String {
        return "ClassInfo(internalName='$internalName', access=$access, annotations=$annotations, nestedHostClass=$nestedHostClass, outerClass=$outerClass, superClass='$superClass', interfaces=$interfaces, signature=$signature, methods=$methods, packageName='$packageName')"
    }


}