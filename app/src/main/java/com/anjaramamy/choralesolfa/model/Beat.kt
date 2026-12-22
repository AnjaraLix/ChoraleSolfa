package com.anjaramamy.choralesolfa.model

/**
 * One beat position, subdivided into one or more note events whose durations sum to 1 beat.
 * A single undivided beat has exactly one event of Duration.FULL.
 */
data class Beat(val events: List<NoteEvent>)
