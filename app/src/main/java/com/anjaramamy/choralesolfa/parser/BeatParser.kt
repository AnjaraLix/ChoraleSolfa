package com.anjaramamy.choralesolfa.parser

import com.anjaramamy.choralesolfa.model.Beat
import com.anjaramamy.choralesolfa.model.Duration
import com.anjaramamy.choralesolfa.model.NoteEvent

object BeatParser {

    fun parse(cell: String): Beat {
        val trimmed = cell.trim()

        if (trimmed.isEmpty()) {
            return Beat(listOf(NoteEvent.Rest(Duration.FULL)))
        }

        if (trimmed == "-" || trimmed == "–") {
            return Beat(listOf(NoteEvent.Hold(Duration.FULL)))
        }

        // `.,` must be checked before `.` — it is a single dotted-rhythm marker
        val dottedIndex = trimmed.indexOf(".,")
        if (dottedIndex > 0) {
            val left = trimmed.substring(0, dottedIndex)
            val right = trimmed.substring(dottedIndex + 2)
            return Beat(
                listOf(
                    noteOrHold(left, Duration.THREE_QUARTER),
                    noteOrHold(right, Duration.QUARTER),
                )
            )
        }

        val dotIndex = trimmed.indexOf('.')
        if (dotIndex == 0) {
            // `.m` = syncopation: rest ½ then note ½
            val right = trimmed.substring(1)
            return Beat(
                listOf(
                    NoteEvent.Rest(Duration.HALF),
                    noteOrHold(right, Duration.HALF),
                )
            )
        }
        if (dotIndex > 0) {
            // `d.r` = two halves
            val left = trimmed.substring(0, dotIndex)
            val right = trimmed.substring(dotIndex + 1)
            return Beat(
                listOf(
                    noteOrHold(left, Duration.HALF),
                    noteOrHold(right, Duration.HALF),
                )
            )
        }

        return Beat(listOf(noteOrHold(trimmed, Duration.FULL)))
    }

    private fun noteOrHold(token: String, duration: Duration): NoteEvent {
        if (token == "-" || token == "–") return NoteEvent.Hold(duration)
        val pitch = NoteParser.parse(token)
        return if (pitch != null) NoteEvent.Sounding(pitch, duration)
        else NoteEvent.Rest(duration)
    }
}