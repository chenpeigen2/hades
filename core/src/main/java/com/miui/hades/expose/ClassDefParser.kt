package com.miui.hades.expose

import com.miui.hades.annotation.Constructor
import com.miui.hades.annotation.Getter
import com.miui.hades.annotation.Linker
import com.miui.hades.annotation.Setter
import com.miui.hades.jvm.AnnotationInfo
import com.miui.hades.jvm.ClassInfo
import com.miui.hades.jvm.utils.Types
import com.miui.hades.utils.Diagnose
import java.lang.reflect.Modifier

private val CONSTRUCTOR = Types.getDescriptor(Constructor::class.java)
private val GETTER = Types.getDescriptor(Getter::class.java)
private val SETTER = Types.getDescriptor(Setter::class.java)
private val LINKER = Types.getDescriptor(Linker::class.java)
private val METHOD_ANNOTATIONS = listOf(CONSTRUCTOR, GETTER, SETTER, LINKER)

class ClassDefParser(private val classInfo: ClassInfo, private val diagnose: Diagnose) {
    private val linkers = mutableListOf<LinkerDef>()
    private val constructors = mutableListOf<ConstructorDef>()
    private val methods = mutableListOf<MethodDef>()
    private val fields = mutableListOf<FieldDef>()

    fun parse(): ClassDef {
        val headerParser = ClassHeaderParser(classInfo, diagnose)
        val header = headerParser.parse()
        parseMethods(header)
        return ClassDef(header, linkers, constructors, methods, fields)
    }

    private fun parseMethods(header: ClassHeader) {
        val fieldsParser = FieldsParser()
        for (method in classInfo.methods) {
            if (!Modifier.isStatic(method.access) && !Modifier.isAbstract(method.access)) {
                throw ParseException("parse ${method.name} failed: default method is not supported")
            }

            val annotation: AnnotationInfo?
            val annotations = method.annotations.filter { it.descriptor in METHOD_ANNOTATIONS }
            if (annotations.isEmpty()) {
                annotation = null
            } else if (annotations.size > 1) {
                throw ParseException("too many annotations in ${method.name}")
            } else {
                annotation = annotations.single()
            }

            when (annotation?.descriptor) {
                null -> methods.add(
                    MethodDef(method.name, Modifier.isStatic(method.access), method.parameterTypes, method.returnType)
                )
                CONSTRUCTOR -> constructors.add(ConstructorParser(header, method).parse())
                GETTER -> fieldsParser.consumeGetter(method, annotation)
                SETTER -> fieldsParser.consumeSetter(method, annotation)
                LINKER -> linkers.add(LinkerParser(header, method).parse())
            }
        }
        fields.addAll(fieldsParser.parse())
    }
}