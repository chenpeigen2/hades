package com.miui.hades.expose

import com.miui.hades.jvm.AnnotationInfo
import com.miui.hades.jvm.MethodInfo
import com.miui.hades.jvm.TypeId

class FieldsParser {
    private val getters = mutableMapOf<String, String>()
    private val setters = mutableMapOf<String, String>()
    private val fields = mutableMapOf<String, TypeId>()

    fun parse(): List<FieldDef> {
        val out = mutableListOf<FieldDef>()
        for ((field, type) in fields) {
            out.add(FieldDef(field, type, getters[field], setters[field]))
        }
        return out
    }

    internal fun consumeGetter(methodInfo: MethodInfo, annotation: AnnotationInfo) {
        if (methodInfo.parameterTypes.isNotEmpty()) {
            throw ParseException("${methodInfo.descriptor} is a getter, should not have parameters.")
        }

        val getterName = methodInfo.name
        val fieldType = methodInfo.returnType
        if (fieldType == TypeId.VOID) {
            throw ParseException("${methodInfo.descriptor} is a getter, return type should not be void.")
        }

        val fieldName = parseSingleAnnotation<String>(annotation, "value") {
            if (it.isEmpty()) {
                "value should not be empty in ${annotation.descriptor}"
            } else {
                null
            }
        }

        storeFieldType(fieldName, fieldType)
        storeAccessor(fieldName, getterName, getters)
    }

    internal fun consumeSetter(methodInfo: MethodInfo, annotation: AnnotationInfo) {
        if (methodInfo.returnType != TypeId.VOID) {
            throw ParseException("${methodInfo.descriptor} is a setter, return type should be void.")
        }

        if (methodInfo.parameterTypes.isEmpty() || methodInfo.parameterTypes.size > 1) {
            throw ParseException("${methodInfo.descriptor} is a setter, should have one parameter.")
        }

        val fieldType = methodInfo.parameterTypes.single()

        val fieldName = parseSingleAnnotation<String>(annotation, "value") {
            if (it.isEmpty()) {
                "value should not be empty in ${annotation.descriptor}"
            } else {
                null
            }
        }

        val setterName = methodInfo.name
        storeFieldType(fieldName, fieldType)
        storeAccessor(fieldName, setterName, setters)
    }

    private fun storeAccessor(field: String, accessor: String, container: MutableMap<String, String>) {
        val exists = container[field]
        if (field in container) {
            throw ParseException("$field's accessor defined multiple times: $exists vs $accessor")
        }
        container[field] = accessor
    }

    private fun storeFieldType(name: String, type: TypeId) {
        val exists = fields[name]
        if (exists != null && exists != type) {
            throw ParseException("$name defined multiple times and type mismatch: $exists vs $type")
        } else if (exists == null) {
            fields[name] = type
        }
    }

    @kotlin.jvm.Throws(ParseException::class)
    private inline fun <reified T> parseSingleAnnotation(
        annotation: AnnotationInfo, key: String,
        verify: (T) -> String?
    ): T {
        if (annotation.values.isEmpty()) {
            throw ParseException("$key should be declared in ${annotation.descriptor}.")
        } else if (annotation.values.size > 1) {
            throw ParseException("too many parameters in ${annotation.descriptor}.")
        }
        val value = annotation.values["value"]
        if (value !is T) {
            throw ParseException("value type of $key in ${annotation.descriptor} should be String.")
        }

        val error = verify(value)
        if (error != null) {
            throw ParseException(error)
        }

        return value
    }
}