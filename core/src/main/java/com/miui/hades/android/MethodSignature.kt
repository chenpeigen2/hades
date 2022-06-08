package com.miui.hades.android

class MethodSignature {
    private var packageName: String
    private var className: String
    private var methodName: String
    private var methodDescriptor: String

    private var signature: String

    constructor(packageName: String, className: String, methodName: String, methodDescriptor: String) {
        this.packageName = packageName
        this.className = className
        this.methodName = methodName
        this.methodDescriptor = methodDescriptor
        this.signature = buildSignature()
    }

    constructor(signature: String) {
        this.signature = signature
        val parts = signature.split(";->")
        val fullClassName = parts[0].substring(1)
        this.packageName = fullClassName.substringBeforeLast("/")
        this.className = fullClassName.substringAfterLast("/")
        this.methodName = parts[1].substringBefore('(')
        this.methodDescriptor = parts[1].substring(this.methodName.length)
    }

    private fun buildSignature(): String {
        return buildString {
            append("L")
            append(packageName)
            append("/")
            append(className)
            append(";->")
            append(methodName)
            append(methodDescriptor)
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as MethodSignature

        if (signature != other.signature) {
            return false
        }
        return true
    }

    override fun hashCode(): Int {
        return signature.hashCode()
    }
}