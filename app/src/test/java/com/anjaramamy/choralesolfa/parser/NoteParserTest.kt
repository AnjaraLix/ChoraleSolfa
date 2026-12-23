package com.anjaramamy.choralesolfa.parser

import com.anjaramamy.choralesolfa.model.Alteration
import com.anjaramamy.choralesolfa.model.Octave
import com.anjaramamy.choralesolfa.model.Pitch
import com.anjaramamy.choralesolfa.model.Syllable
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class NoteParserTest {

    @Test
    fun basicNote() {
        assertEquals(Pitch(Syllable.D), NoteParser.parse("d"))
    }

    @Test
    fun highOctave() {
        assertEquals(Pitch(Syllable.S, octave = Octave.HIGH), NoteParser.parse("s'"))
    }

    @Test
    fun lowOctave() {
        assertEquals(Pitch(Syllable.S, octave = Octave.LOW), NoteParser.parse("s,"))
    }

    @Test
    fun chromaticSharp() {
        assertEquals(Pitch(Syllable.F, Alteration.SHARP), NoteParser.parse("fi"))
    }

    @Test
    fun chromaticFlat() {
        assertEquals(Pitch(Syllable.T, Alteration.FLAT), NoteParser.parse("ta"))
    }

    @Test
    fun chromaticWithLowOctave() {
        assertEquals(Pitch(Syllable.S, Alteration.SHARP, Octave.LOW), NoteParser.parse("si,"))
    }

    @Test
    fun unknownToken() {
        assertNull(NoteParser.parse("x"))
    }

    @Test
    fun emptyToken() {
        assertNull(NoteParser.parse(""))
    }
}