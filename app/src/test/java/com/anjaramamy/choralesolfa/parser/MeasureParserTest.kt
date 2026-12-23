package com.anjaramamy.choralesolfa.parser

import com.anjaramamy.choralesolfa.model.NoteEvent
import com.anjaramamy.choralesolfa.model.Octave
import com.anjaramamy.choralesolfa.model.Pitch
import com.anjaramamy.choralesolfa.model.Syllable
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MeasureParserTest {

    @Test fun singleBeat() {
        val measure = MeasureParser.parse("d")
        assertEquals(1, measure.beats.size)
    }

    @Test fun fourBeats() {
        val measure = MeasureParser.parse("d : m : s : d'")
        assertEquals(4, measure.beats.size)
    }

    @Test fun firstBeatPitch() {
        val measure = MeasureParser.parse("d : m : s : d'")
        val event = measure.beats[0].events[0] as NoteEvent.Sounding
        assertEquals(Pitch(Syllable.D), event.pitch)
    }

    @Test fun lastBeatHighOctave() {
        val measure = MeasureParser.parse("d : m : s : d'")
        val event = measure.beats[3].events[0] as NoteEvent.Sounding
        assertEquals(Pitch(Syllable.D, octave = Octave.HIGH), event.pitch)
    }

    @Test fun beatWithSubdivision() {
        val measure = MeasureParser.parse("d.r : m")
        assertEquals(2, measure.beats.size)
        assertEquals(2, measure.beats[0].events.size)
        assertEquals(1, measure.beats[1].events.size)
    }

    @Test fun holdBeat() {
        val measure = MeasureParser.parse("d : –")
        assertTrue(measure.beats[1].events[0] is NoteEvent.Hold)
    }

    @Test fun restBeat() {
        val measure = MeasureParser.parse("d : ")
        assertTrue(measure.beats[1].events[0] is NoteEvent.Rest)
    }
}
