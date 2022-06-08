package com.miui.hades.android

class FieldSignature {
    private var packageName: String
    private var className: String
    private var fieldName: String
    private var fieldDescriptor: String

    private var signature: String

    constructor(packageName: String, className: String, fieldName: String, fieldDescriptor: String) {
        this.packageName = packageName
        this.className = className
        this.fieldName = fieldName
        this.fieldDescriptor = fieldDescriptor
        this.signature = buildSignature()
    }

    constructor(signature: String) {
        this.signature = signature
        val parts = signature.split(";->")
        val fullClassName = parts[0].substring(1)
        this.packageName = fullClassName.substringBeforeLast("/")
        this.className = fullClassName.substringAfterLast("/")
        this.fieldName = parts[1].substringBefore(":")
        this.fieldDescriptor = parts[1].substringAfter(":")
    }

    private fun buildSignature(): String {
        return buildString {
            append("L")
            append(packageName)
            append("/")
            append(className)
            append(";->")
            append(fieldName)
            append(":")
            append(fieldDescriptor)
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as FieldSignature

        if (signature != other.signature) {
            return false
        }
        return true
    }

    override fun hashCode(): Int {
        return signature.hashCode()
    }
}