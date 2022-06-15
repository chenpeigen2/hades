package com.miui.hades.generate

class Constructor constructor(
    private val simpleName: String,
    private val exposedClassName: String,
) : JavaFileFragment {

    override fun toJava(): String {
        return """
            private $exposedClassName instance;
            
            public $simpleName(${exposedClassName} instance) {
                this.instance = instance;
            }
        """.trimIndent()
    }
}