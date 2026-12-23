package com.anjaramamy.choralesolfa.parser

import com.anjaramamy.choralesolfa.model.NoteEvent
import com.anjaramamy.choralesolfa.model.Pitch
import com.anjaramamy.choralesolfa.model.Syllable
import com.anjaramamy.choralesolfa.model.TimeSignature
import com.anjaramamy.choralesolfa.model.Voice
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SolfaParserTest {

    private val simpleHymn = """
        1. HYMNE DE TEST
        Do dia C  4/4

        | d : m : s : d' | d' : t : l : s |
        | s : s : s : m  | m  : r : d : d  |
        | m : m : m : d' | s  : f : m : m  |
        | d : d : d : d  | d  : d : d : d  |
    """.trimIndent()

    @Test fun oneSection() {
        val score = SolfaParser.parse(simpleHymn)
        assertEquals(1, score.sections.size)
    }

    @Test fun title() {
        val score = SolfaParser.parse(simpleHymn)
        assertEquals("1. HYMNE DE TEST", score.title)
    }

    @Test fun keyIsC() {
        val score = SolfaParser.parse(simpleHymn)
        assertEquals("C", score.sections[0].key.tonic)
    }

    @Test fun timeSignatureIs44() {
        val score = SolfaParser.parse(simpleHymn)
        assertEquals(TimeSignature.FOUR_FOUR, score.sections[0].timeSignature)
    }

    @Test fun noTempo() {
        val score = SolfaParser.parse(simpleHymn)
        assertNull(score.sections[0].tempo)
    }

    @Test fun allFourVoicesPresent() {
        val voices = SolfaParser.parse(simpleHymn).sections[0].voices
        assertEquals(4, voices.size)
        assertTrue(Voice.SOPRANO in voices)
        assertTrue(Voice.ALTO in voices)
        assertTrue(Voice.TENOR in voices)
        assertTrue(Voice.BASS in voices)
    }

    @Test fun sopranoHasTwoMeasures() {
        val soprano = SolfaParser.parse(simpleHymn).sections[0].voices[Voice.SOPRANO]
        assertEquals(2, soprano?.size)
    }

    @Test fun sopranoFirstNote() {
        val soprano = SolfaParser.parse(simpleHymn).sections[0].voices[Voice.SOPRANO]!!
        val event = soprano[0].beats[0].events[0] as NoteEvent.Sounding
        assertEquals(Pitch(Syllable.D), event.pitch)
    }

    @Test fun tempoWord() {
        val withTempo = simpleHymn.replace("4/4", "4/4 Miadana")
        val score = SolfaParser.parse(withTempo)
        assertNotNull(score.sections[0].tempo)
    }

    @Test fun flatKey() {
        val withFlatKey = simpleHymn.replace("Do dia C", "Do dia Eb")
        val score = SolfaParser.parse(withFlatKey)
        assertEquals("Eb", score.sections[0].key.tonic)
    }
}
