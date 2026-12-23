package com.anjaramamy.choralesolfa.parser

import com.anjaramamy.choralesolfa.model.NoteEvent
import com.anjaramamy.choralesolfa.model.Octave
import com.anjaramamy.choralesolfa.model.Pitch
import com.anjaramamy.choralesolfa.model.Syllable
import org.junit.Assert.assertEquals
import org.junit.Test

class VoiceLineParserTest {

    @Test fun twoMeasures() {
        val measures = VoiceLineParser.parse("| d : m : s : d' | d' : t : l : s |")
        assertEquals(2, measures.size)
    }

    @Test fun fourBeatsPerMeasure() {
        val measures = VoiceLineParser.parse("| d : m : s : d' | d' : t : l : s |")
        assertEquals(4, measures[0].beats.size)
        assertEquals(4, measures[1].beats.size)
    }

    @Test fun firstNote() {
        val measures = VoiceLineParser.parse("| d : m : s : d' | d' : t : l : s |")
        val event = measures[0].beats[0].events[0] as NoteEvent.Sounding
        assertEquals(Pitch(Syllable.D), event.pitch)
    }

    @Test fun highOctaveInFirstMeasure() {
        val measures = VoiceLineParser.parse("| d : m : s : d' | d' : t : l : s |")
        val event = measures[0].beats[3].events[0] as NoteEvent.Sounding
        assertEquals(Pitch(Syllable.D, octave = Octave.HIGH), event.pitch)
    }

    @Test fun holdMeasure() {
        val measures = VoiceLineParser.parse("| d : – : – : – |")
        assertEquals(1, measures.size)
        assertEquals(4, measures[0].beats.size)
        val hold = measures[0].beats[1].events[0]
        assertEquals(NoteEvent.Hold(com.anjaramamy.choralesolfa.model.Duration.FULL), hold)
    }

    @Test fun singleMeasure() {
        val measures = VoiceLineParser.parse("| s : l : t : d' |")
        assertEquals(1, measures.size)
        val event = measures[0].beats[0].events[0] as NoteEvent.Sounding
        assertEquals(Pitch(Syllable.S), event.pitch)
    }
}
