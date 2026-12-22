package com.anjaramamy.choralesolfa.model

/**
 * A continuous passage sharing the same key and time signature.
 * A modulation (`Do dia X` above a measure) starts a new section.
 *
 * [voices] maps each present voice to its measures; absent voices have no entry.
 * All voice measure lists have the same length.
 */
data class Section(
    val key: Key,
    val timeSignature: TimeSignature,
    val tempo: Tempo? = null,
    val voices: Map<Voice, List<Measure>>,
)
