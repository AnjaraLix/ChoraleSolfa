package com.anjaramamy.choralesolfa.model

/**
 * The key: `Do dia X` or `Do = X` in the score.
 * [tonic] is the concert pitch of Do, e.g. "C", "Eb", "Bb", "Ab", "Gb".
 * [alternatives] is non-empty when the score allows two keys ("Do dia F ou G").
 */
data class Key(val tonic: String, val alternatives: List<String> = emptyList())
