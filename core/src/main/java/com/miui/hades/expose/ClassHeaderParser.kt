package com.miui.hades.expose

import com.miui.hades.annotation.Expose
import com.miui.hades.jvm.ClassInfo
import com.miui.hades.jvm.TypeId
import com.miui.hades.jvm.utils.Types
import com.miui.hades.utils.Diagnose
import java.lang.reflect.Modifier

class ClassHeaderParser(private val classInfo: ClassInfo, private val diagnose: Diagnose) {

    internal fun parse(): ClassHeader {
        val hiddenClass = parseHiddenClass()

        if (!Modifier.isInterface(classInfo.access)) {
            throw ParseException("parsing {${classInfo.internalName}} failed: only interface is supported")
        }

        if (classInfo.interfaces.isNotEmpty()) {
            throw ParseException("parsing {${classInfo.internalName}} failed: extending interfaces is not supported")
        }

        if (!Modifier.isPublic(classInfo.access)) {
            diagnose.warning("${classInfo.internalName} is not public, will be exposed.")
        }

        if (classInfo.outerClass != null || classInfo.nestedHostClass != null) {
            throw ParseException("nested class is not supported: ${classInfo.internalName}.")
        }

        return ClassHeader(
            Modifier.PUBLIC,
            classInfo.internalName.substringAfterLast('/').replace('/', '.'),
            classInfo.packageName.replace('/', '.'),
            hiddenClass
        )
    }

    internal fun parseHiddenClass(): TypeId {
        val annotations = classInfo.annotations.filter { it.descriptor == Types.getDescriptor(Expose::class.java) }
        if (annotations.size != 1) {
            throw ParseException("${classInfo.internalName} is not annotated correct, single @Expose expected.")
        }

        val expose = annotations.single()
        var hiddenClassName: String? = null
        for ((key, value) in expose.values) {
            if (key == "value") {
                if (value is String) {
                    hiddenClassName = value
                } else {
                    throw ParseException("${value?.javaClass} is not supported by @Expose.value in ${classInfo.internalName}")
                }
            } else {
                throw ParseException("unsupported parameter found for @Expose: $key in ${classInfo.internalName}")
            }
        }

        return TypeId.fromClassName(hiddenClassName)
    }
}