package com.anjaramamy.choralesolfa.model

/**
 * Tempo indication.
 *   Word — italic Malagasy word after the time signature (e.g. "Miadana", "Kingakinga")
 *   Bpm  — explicit metronome value, rare, Bà gasy scores only (e.g. "Tempo 105")
 */
sealed class Tempo {
    data class Word(val value: String) : Tempo()
    data class Bpm(val value: Int) : Tempo()
}
