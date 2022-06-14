package com.miui.hades.gradle

import org.gradle.api.DefaultTask
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.file.FileCollection
import org.gradle.api.tasks.InputFiles
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.TaskAction
import java.io.File

abstract class GenerateExposeSources : DefaultTask() {
    @get:InputFiles
    lateinit var stubs: FileCollection

    @get:OutputDirectory
    abstract val destinationDir: DirectoryProperty

    @TaskAction
    private fun exec() {

    }
}