package com.miui.hades.utils

import java.io.Writer

class SimpleIndentWriter(private val writer: Writer, private val size: Int = 4) : IndentWriter {
    private var indent: Int = 0

    override fun writeLine(line: CharSequence) {
        line.split('\n').forEach {
            writeLine(it)
        }
    }

    private fun writeLine(raw: String) {
        val line = raw.trim()
        if (line.isEmpty()) {
            writer.write("\n")
            return
        }

        val first = line.first()
        if (first == ')' || first == '}') {
            indent -= size
        }

        writer.write(" ".repeat(indent))
        writer.write(line)
        writer.write("\n")

        val last = line.last()
        if (last == '(' || line.last() == '{') {
            indent += size
        }
    }
}