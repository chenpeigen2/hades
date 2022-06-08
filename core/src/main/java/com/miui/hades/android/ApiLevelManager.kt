package com.miui.hades.android

import java.io.File
import java.io.IOException

class ApiLevelManager(hiddenApiFlagsCsv: File) {
    private val methodLevels = hashMapOf<MethodSignature, List<ApiLevel>>()
    private val fieldLevels = hashMapOf<FieldSignature, List<ApiLevel>>()

    init {
        if (!hiddenApiFlagsCsv.exists()) {
            throw IOException("csv file: ${hiddenApiFlagsCsv.path} doesn't exist")
        }
        hiddenApiFlagsCsv.useLines { lines ->
            lines.forEach { line ->
                extractLine(line)
            }
        }
    }

    fun lookupApiLevelForMethod(methodSignature: MethodSignature): List<ApiLevel>? {
        return methodLevels[methodSignature]
    }

    fun lookupApiLevelForField(fieldSignature: FieldSignature): List<ApiLevel>? {
        return fieldLevels[fieldSignature]
    }

    private fun extractLine(line: String) {
        if (line[0] != 'L') {
            throw IllegalArgumentException("Expected to start with 'L': $line")
        }

        val lineParts = line.split(",")
        val apiString = lineParts.subList(1, lineParts.size)
        val apis = mutableListOf<ApiLevel>()
        apiString.forEach { api ->
            val level = ApiLevel.from(api)
            if (level == null) {
                println("Unrecognized API $api")
            } else {
                apis.add(level)
            }
        }

        val signature = lineParts[0]
        if (signature.contains(":")) {
            fieldLevels[FieldSignature(signature)] = apis
        } else {
            methodLevels[MethodSignature(signature)] = apis
        }
    }
}