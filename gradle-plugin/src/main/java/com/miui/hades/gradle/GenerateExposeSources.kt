package com.miui.hades.gradle

import com.miui.hades.expose.ClassDefParser
import com.miui.hades.generate.Assembler
import com.miui.hades.generate.JavaFileProducer
import com.miui.hades.generate.getJavaFile
import com.miui.hades.generate.getPackageDir
import com.miui.hades.gradle.utils.LogDiagnose
import com.miui.hades.jvm.Parser
import org.gradle.api.DefaultTask
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.file.FileCollection
import org.gradle.api.tasks.InputFiles
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.TaskAction
import java.io.File
import java.io.IOException

abstract class GenerateExposeSources : DefaultTask() {
    @get:InputFiles
    lateinit var stubs: FileCollection

    @get:OutputDirectory
    abstract val destinationDir: DirectoryProperty

    @TaskAction
    private fun exec() {
        val archive = Parser.parse(stubs.singleFile)
        val diagnose = LogDiagnose(project.logger)

        for (classInfo in archive.classes) {
            val exposeDef = ClassDefParser(classInfo, diagnose).parse()
            val unit = Assembler.assemble(exposeDef)

            output(unit.interfaceFile)
            output(unit.implementationFile)
        }
    }

    private fun output(producer: JavaFileProducer) {
        val packageDir = producer.getPackageDir(destinationDir.asFile.get())
        val javaFile = producer.getJavaFile(destinationDir.asFile.get())

        if (!packageDir.exists() && !packageDir.mkdirs()) {
            throw IOException("mkdir at $javaFile failed")
        }

        javaFile.writeText(producer.content)
    }
}