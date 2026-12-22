package com.anjaramamy.choralesolfa.model

/** One measure: a list of beats delimited by the tall bar `|` in the sol-fa text. */
data class Measure(val beats: List<Beat>)
