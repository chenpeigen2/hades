package com.miui.hades.gradle.android

import org.gradle.api.Plugin
import org.gradle.api.Project
import java.lang.reflect.Method

private const val BASE_PLUGIN_CLASS = "com.android.build.gradle.api.AndroidBasePlugin"

object GradlePlugin {
    fun findCompileSdkVersion(project: Project): String? {
        val android = project.extensions.findByName("android")
        if (android == null) {
            project.logger.warn("android { } block is not found, maybe plugins not applied")
            return null
        }
        return tryGetCompileSdk(android)
    }

    private fun tryGetCompileSdk(extension: Any): String {
        for (method in extension.javaClass.declaredMethods) {
            if (method.maybeCompileSdkVersionGetter()) {
                val value = method.invoke(extension)
                if (value == null || value.toString().isEmpty()) {
                    continue
                }

                val stringValue = value.toString()
                val prefix = "android-"
                if (stringValue.startsWith(prefix)) {
                    return stringValue.substring(prefix.length)
                } else {
                    return stringValue
                }
            }
        }
        return ""
    }

    private fun Method.maybeCompileSdkVersionGetter(): Boolean {
        return (returnType == Int::class.java || returnType == String::class.java)
                && name.maybeCompileSdkVersionGetter()
    }

    private fun String.maybeCompileSdkVersionGetter(): Boolean {
        val ignoreCased = uppercase()
        return ignoreCased.contains("COMPILE") &&
                (ignoreCased.contains("VERSION") || ignoreCased.contains("PREVIEW"))
    }

    fun isPluginsApplied(project: Project): Boolean {
        val basePluginClass = findBasePluginClass()
        if (basePluginClass == null) {
            project.logger.warn("{} not found, maybe android gradle plugin not in classpath", BASE_PLUGIN_CLASS)
            return false
        }

        if (project.plugins.hasPlugin(basePluginClass)) {
            return true
        }

        project.logger.warn("{} not applied, maybe android gradle plugins not applied", BASE_PLUGIN_CLASS)

        if (project.extensions.findByName("android") != null) {
            project.logger.warn("found extension block android { }, maybe plugin was applied.")
            return true
        }
        return false
    }

    private fun findBasePluginClass(): Class<out Plugin<*>>? {
        try {
            val pluginClass = Class.forName(BASE_PLUGIN_CLASS)
            if (Plugin::class.java.isAssignableFrom(pluginClass)) {
                return pluginClass as Class<out Plugin<*>>
            } else {
                return null
            }
        } catch (e: ClassNotFoundException) {
            return null
        }
    }

}