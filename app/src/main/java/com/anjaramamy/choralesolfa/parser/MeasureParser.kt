package com.anjaramamy.choralesolfa.parser

import com.anjaramamy.choralesolfa.model.Measure

object MeasureParser {

    fun parse(content: String): Measure {
        val beats = content.split(":").map { BeatParser.parse(it) }
        return Measure(beats)
    }
}