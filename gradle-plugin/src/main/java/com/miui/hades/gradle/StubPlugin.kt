package com.miui.hades.gradle

import com.miui.hades.gradle.android.CompileOptions
import com.miui.hades.gradle.android.CompileOptionsImpl
import com.miui.hades.gradle.android.SdkLoader
import org.gradle.api.Plugin
import org.gradle.api.Project

open class StubPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        val sdkOptions = CompileOptionsImpl()
        target.extensions.add(CompileOptions::class.java, "stub", sdkOptions)

        target.afterEvaluate {
            if (sdkOptions.sdk.isNotEmpty()) {
                setupSdkDependency(it, sdkOptions.sdk)
            } else {
                it.logger.info("compile sdk not specified, skip setup sdk dependency.")
            }
        }
    }

    private fun ensureJavaPlugin(project: Project) {
        if (!project.plugins.hasPlugin("java")) {
            project.logger.info("applying java plugin")
            project.plugins.apply("java")
        }
    }

    private fun setupSdkDependency(project: Project, requestVersion: String) {
        ensureJavaPlugin(project)

        val sdkLoader = SdkLoader(project)
        val sdkDependency = project.files(sdkLoader.getAndroidJar(requestVersion))
        project.dependencies.add("compileOnly", sdkDependency)
    }
}