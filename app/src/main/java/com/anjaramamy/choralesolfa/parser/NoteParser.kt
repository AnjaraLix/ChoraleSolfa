package com.anjaramamy.choralesolfa.parser

import com.anjaramamy.choralesolfa.model.Alteration
import com.anjaramamy.choralesolfa.model.Octave
import com.anjaramamy.choralesolfa.model.Pitch
import com.anjaramamy.choralesolfa.model.Syllable

object NoteParser {
    fun parse(token: String): Pitch? {
        var input = token.trim()
        if (input.isEmpty()) return null

        val octave = when {
            input.endsWith("'") -> {
                input = input.dropLast(1); Octave.HIGH
            }

            input.endsWith(",") -> {
                input = input.dropLast(1); Octave.LOW
            }

            else -> Octave.MID
        }
        val (syllable, alteration) = when (input) {
            "d" -> Syllable.D to Alteration.NATURAL
            "di" -> Syllable.D to Alteration.SHARP
            "r" -> Syllable.R to Alteration.NATURAL
            "ri" -> Syllable.R to Alteration.SHARP
            "ra" -> Syllable.R to Alteration.FLAT
            "m" -> Syllable.M to Alteration.NATURAL
            "ma" -> Syllable.M to Alteration.FLAT
            "f" -> Syllable.F to Alteration.NATURAL
            "fi" -> Syllable.F to Alteration.SHARP
            "s" -> Syllable.S to Alteration.NATURAL
            "si" -> Syllable.S to Alteration.SHARP
            "l" -> Syllable.L to Alteration.NATURAL
            "li" -> Syllable.L to Alteration.SHARP
            "la" -> Syllable.L to Alteration.FLAT
            "t" -> Syllable.T to Alteration.NATURAL
            "ta" -> Syllable.T to Alteration.FLAT
            else -> return null
        }
        return Pitch(syllable, alteration, octave)
    }
}