package com.miui.hades.generate

import com.miui.hades.jvm.TypeId

data class Parameter
constructor(val name: String, val type: TypeId) : JavaFileFragment {
    override fun toJava(): String {
        return "${type.className} $name"
    }

    companion object {
        fun generate(types: List<TypeId>, prefix: String = "param_"): List<Parameter> {
            return types.mapIndexed { index, typeId ->
                Parameter("$prefix$index", typeId)
            }
        }
    }
}
