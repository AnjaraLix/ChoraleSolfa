package com.anjaramamy.choralesolfa.parser

import com.anjaramamy.choralesolfa.model.Key
import com.anjaramamy.choralesolfa.model.Score
import com.anjaramamy.choralesolfa.model.Section
import com.anjaramamy.choralesolfa.model.Tempo
import com.anjaramamy.choralesolfa.model.TimeSignature
import com.anjaramamy.choralesolfa.model.Voice

object SolfaParser {

    fun parse(text: String): Score {
        val lines = text.lines().map { it.trim() }.filter { it.isNotEmpty() }

        val title = lines.firstOrNull() ?: ""

        val headerLine = lines.firstOrNull { "Do" in it } ?: ""
        val key = parseKey(headerLine)
        val timeSignature = parseTimeSignature(headerLine)
        val tempo = parseTempo(headerLine)

        val voiceLines = lines.filter { it.startsWith("|") }

        val voices = mapOf(
            Voice.SOPRANO to VoiceLineParser.parse(voiceLines.getOrElse(0) { "" }),
            Voice.ALTO to VoiceLineParser.parse(voiceLines.getOrElse(1) { "" }),
            Voice.TENOR to VoiceLineParser.parse(voiceLines.getOrElse(2) { "" }),
            Voice.BASS to VoiceLineParser.parse(voiceLines.getOrElse(3) { "" }),
        )

        val section = Section(key, timeSignature, tempo, voices)
        return Score(title = title, sections = listOf(section))
    }

    private fun parseKey(header: String): Key {
        val match = Regex("""Do[^\s]*\s+(?:dia|=)\s+(\S+)""").find(header)
        val tonic = match?.groupValues?.get(1) ?: "C"
        return Key(tonic)
    }

    private fun parseTimeSignature(header: String): TimeSignature {
        val match = Regex("""(\d)/(\d)""").find(header)
        val num = match?.groupValues?.get(1)?.toIntOrNull() ?: 4
        val den = match?.groupValues?.get(2)?.toIntOrNull() ?: 4
        return TimeSignature(num, den)
    }

    private fun parseTempo(header: String): Tempo? {
        val match = Regex("""\d/\d\s+(\S+)""").find(header)
        val word = match?.groupValues?.get(1)?.trim()
        return if (word.isNullOrEmpty()) null else Tempo.Word(word)
    }
}