package com.miui.hades.gradle.utils

import com.miui.hades.utils.Diagnose
import org.gradle.api.logging.Logger

class LogDiagnose(private val logger: Logger) : Diagnose {
    override fun info(msg: String) {
        logger.info(msg)
    }

    override fun warning(msg: String) {
        logger.warn(msg)
    }

    override fun error(msg: String) {
        logger.error(msg)
    }

    override fun fatal(msg: String) {
        throw RuntimeException(msg)
    }
}