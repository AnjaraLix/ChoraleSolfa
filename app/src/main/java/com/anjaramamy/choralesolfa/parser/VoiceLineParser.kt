package com.anjaramamy.choralesolfa.parser

import com.anjaramamy.choralesolfa.model.Measure

object VoiceLineParser {

    fun parse(line: String): List<Measure> {
        return line.split("|").map { it.trim() }.filter { it.isNotEmpty() }
            .map { MeasureParser.parse(it) }
    }
}