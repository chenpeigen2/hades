package com.miui.hades.generate

class ReflectImplementation(
    override val packageName: String,
    override val simpleName: String,
    val interfaceFullName: String
) : JavaFileProducer {
    override val content: String
        get() {
            return """
            package $packageName;

            public final class $simpleName implements $interfaceFullName {
            }
        """.trimIndent()
        }
}