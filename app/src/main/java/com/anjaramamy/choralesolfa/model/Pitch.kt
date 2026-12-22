package com.anjaramamy.choralesolfa.model

/**
 * A pitched note: syllable + chromatic alteration + octave.
 * Examples: Pitch(S, SHARP, LOW) = "si," · Pitch(T, FLAT) = "ta"
 */
data class Pitch(
    val syllable: Syllable,
    val alteration: Alteration = Alteration.NATURAL,
    val octave: Octave = Octave.MID,
)
