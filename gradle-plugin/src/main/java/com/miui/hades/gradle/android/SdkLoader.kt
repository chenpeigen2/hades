package com.miui.hades.gradle.android

import org.gradle.api.Project
import java.nio.file.Path
import java.nio.file.Paths
import java.util.Properties

class SdkLoader(project: Project) {
    private val rootDir: String?

    init {
        val finder = DefaultSdkFiner(project)
        rootDir = finder.findRootDir()
        if (rootDir == null) {
            throw RuntimeException("could not find android sdk location, can be declared using ANDROID_HOME/ANDROID_SDK_ROOT environment or sdk.dir in local.properties")
        }
    }

    fun getAndroidJar(version: String): Path {
        return Paths.get(rootDir, "platform", "android-$version", "android.jar")
    }
}

private interface SdkFinder {
    fun findRootDir(): String?
}

private class DefaultSdkFiner(project: Project) : SdkFinder {
    private val finders = listOf(
        ProjectProperties(project),
        Environment()
    )

    override fun findRootDir(): String? {
        for (finder in finders) {
            val dir = finder.findRootDir()
            if (dir != null) {
                return dir
            }
        }
        return null
    }
}

private class ProjectProperties(private val project: Project) : SdkFinder {

    override fun findRootDir(): String? {
        val rootProject = project.rootProject
        val localProperties = rootProject.file("local.properties")
        if (!localProperties.exists()) {
            return null
        }

        val properties = Properties()
        properties.load(localProperties.reader())

        val local = findByProperty(properties)
        if (local != null) {
            return local
        }

        val project = findByProperty(project.properties)
        if (project != null) {
            return project
        }
        return null
    }

    private fun findByProperty(properties: Map<*, *>): String? {
        val sdkDir = properties["sdk.dir"]
        if (sdkDir != null) {
            return sdkDir.toString()
        }
        return null
    }
}

private class Environment() : SdkFinder {
    override fun findRootDir(): String? {
        val androidHomeDir = System.getenv("ANDROID_HOME")
        if (androidHomeDir != null) {
            return androidHomeDir
        }

        val androidSdkRootDir = System.getenv("ANDROID_SDK_ROOT")
        if (androidSdkRootDir != null) {
            return androidSdkRootDir
        }

        return null
    }
}