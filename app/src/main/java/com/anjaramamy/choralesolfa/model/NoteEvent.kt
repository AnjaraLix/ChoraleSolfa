package com.anjaramamy.choralesolfa.model

/**
 * One atomic event within a beat.
 *
 *   Sounding — a pitched note to play
 *   Rest     — silence (empty cell or `.x` syncopation prefix)
 *   Hold     — continue the previous sounding note (`-` or `–`)
 */
sealed class NoteEvent {
    abstract val duration: Duration

    data class Sounding(val pitch: Pitch, override val duration: Duration) : NoteEvent()
    data class Rest(override val duration: Duration) : NoteEvent()
    data class Hold(override val duration: Duration) : NoteEvent()
}
