package com.miui.hades.gradle

import com.miui.hades.gradle.android.CompileOptions
import com.miui.hades.gradle.android.CompileOptionsImpl
import com.miui.hades.gradle.android.GradlePlugin
import com.miui.hades.gradle.android.SdkLoader
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.file.FileCollection
import org.gradle.api.tasks.bundling.Jar
import org.gradle.api.tasks.compile.JavaCompile

private const val FN_HADES_OUT = "miui.hades"

class ExposePlugin : Plugin<Project> {
    override fun apply(target: Project) {
        val hiddenApiLib = target.configurations.create("hiddenApi")
        val sdkOptions = CompileOptionsImpl()
        target.extensions.add(CompileOptions::class.java, "hiddenApi", sdkOptions)

        target.afterEvaluate {
            setupTasks(it, hiddenApiLib, sdkOptions)
        }
    }

    private fun setupTasks(project: Project, hiddenApiList: FileCollection, compileOptions: CompileOptionsImpl) {
        if (hiddenApiList.isEmpty) {
            project.logger.warn("no libraries found in hiddenApi, skip setup hidden api tasks.")
            return
        }

        if (!GradlePlugin.isPluginsApplied(project)) {
            project.logger.error("android plugins not applied, could not compile hidden apis")
            return
        }

        val generatedSourceDir = project.layout.buildDirectory.dir("$FN_HADES_OUT/sources")
        val generateExposingSources =
            project.tasks.register("generateHiddenApiSources", GenerateExposeSources::class.java) {
                it.group = "hidden-api"
                it.stubs = hiddenApiList
                it.destinationDir.set(generatedSourceDir)
            }

        val sdkVersion: String?
        if (compileOptions.sdk.isEmpty()) {
            sdkVersion = GradlePlugin.findCompileSdkVersion(project)
            project.logger.info("found $sdkVersion from android plugin.")
        } else {
            sdkVersion = compileOptions.sdk
            project.logger.info("$sdkVersion is defined explicitly for hidden api compilation.")
        }

        if (sdkVersion == null) {
            project.logger.error("compileSdkVersion is not found, could not setup JavaCompile tasks. add hiddenApi { compileSdk(xxx) } to build.gradle[.kts]")
            return
        }

        val androidJar = SdkLoader(project).getAndroidJar(sdkVersion)
        val hiddenApiCompile = project.configurations.create("hiddenApiCompile")
        project.dependencies.add(hiddenApiCompile.name, "com.miui.hades:annotation")

        val classesDir = project.layout.buildDirectory.dir("$FN_HADES_OUT/classes")
        val compileHiddenApiTask = project.tasks.register("compileHiddenApiSources", JavaCompile::class.java) {
            it.group = "hidden-api"
            it.source(generatedSourceDir)
            it.classpath = project.files(androidJar).plus(hiddenApiCompile)
            it.destinationDirectory.set(classesDir)
            it.sourceCompatibility = JavaVersion.VERSION_1_8.toString()
            it.targetCompatibility = JavaVersion.VERSION_1_8.toString()
            it.dependsOn(generateExposingSources)
        }

        val artifactDir = project.layout.buildDirectory.dir("$FN_HADES_OUT/artifact")
        val artifactHiddenApiTask = project.tasks.register("jarHiddenApiClasses", Jar::class.java) {
            it.from(compileHiddenApiTask)
            it.destinationDirectory.set(artifactDir)
        }

        project.dependencies.add("compileOnly", hiddenApiList)
        project.dependencies.add("runtimeOnly", project.files(artifactHiddenApiTask))
    }
}