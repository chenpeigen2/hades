package com.miui.hades.generate

import com.miui.hades.expose.ClassDef

object Assembler {

    fun assemble(classDef: ClassDef): CompileUnit {
        val implementationName = "${classDef.header.name}Impl"
        val implementationPackage = classDef.header.packageName
        val implementationFullName = "$implementationPackage.$implementationName"

        val interfaceInfo = Interface(
            classDef.header.access,
            classDef.header.packageName,
            classDef.header.name,
            classDef.header.hiddenClass.className,
            implementationFullName,
            emptyList()
        )

        val implementation = ReflectImplementation(
            packageName = implementationPackage,
            simpleName = implementationName,
            interfaceFullName = classDef.header.fullName
        )

        return CompileUnit(interfaceInfo, implementation)
    }
}