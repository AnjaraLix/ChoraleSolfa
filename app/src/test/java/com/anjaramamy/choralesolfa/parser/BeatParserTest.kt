package com.anjaramamy.choralesolfa.parser

import com.anjaramamy.choralesolfa.model.Duration
import com.anjaramamy.choralesolfa.model.NoteEvent
import com.anjaramamy.choralesolfa.model.Octave
import com.anjaramamy.choralesolfa.model.Pitch
import com.anjaramamy.choralesolfa.model.Syllable
import org.junit.Assert.assertEquals
import org.junit.Test


class BeatParserTest {

    @Test
    fun emptyCell() {
        val beat = BeatParser.parse("")
        assertEquals(listOf(NoteEvent.Rest(Duration.FULL)), beat.events)
    }

    @Test
    fun singleNote() {
        val beat = BeatParser.parse("d")
        assertEquals(listOf(NoteEvent.Sounding(Pitch(Syllable.D), Duration.FULL)), beat.events)
    }

    @Test
    fun hold() {
        val beat = BeatParser.parse("–")
        assertEquals(listOf(NoteEvent.Hold(Duration.FULL)), beat.events)
    }

    @Test
    fun halfBeat() {
        val beat = BeatParser.parse("d.r")
        assertEquals(
            listOf(
                NoteEvent.Sounding(Pitch(Syllable.D), Duration.HALF),
                NoteEvent.Sounding(Pitch(Syllable.R), Duration.HALF),
            ),
            beat.events,
        )
    }

    @Test
    fun dottedRhythm() {
        val beat = BeatParser.parse("r.,d")
        assertEquals(
            listOf(
                NoteEvent.Sounding(Pitch(Syllable.R), Duration.THREE_QUARTER),
                NoteEvent.Sounding(Pitch(Syllable.D), Duration.QUARTER),
            ),
            beat.events,
        )
    }

    @Test
    fun syncopation() {
        val beat = BeatParser.parse(".m")
        assertEquals(
            listOf(
                NoteEvent.Rest(Duration.HALF),
                NoteEvent.Sounding(Pitch(Syllable.M), Duration.HALF),
            ),
            beat.events,
        )
    }

    @Test
    fun holdThenNote() {
        val beat = BeatParser.parse("–.s")
        assertEquals(
            listOf(
                NoteEvent.Hold(Duration.HALF),
                NoteEvent.Sounding(Pitch(Syllable.S), Duration.HALF),
            ),
            beat.events,
        )
    }

    @Test
    fun highOctaveNote() {
        val beat = BeatParser.parse("d'")
        assertEquals(
            listOf(NoteEvent.Sounding(Pitch(Syllable.D, octave = Octave.HIGH), Duration.FULL)),
            beat.events,
        )
    }
}
