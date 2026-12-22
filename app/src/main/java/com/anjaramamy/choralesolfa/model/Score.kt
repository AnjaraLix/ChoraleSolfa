package com.anjaramamy.choralesolfa.model

/**
 * A complete sol-fa score.
 *
 * [collection] — "FFPM", "Antema", "Tsanta", "FF", or null for Bà gasy
 * [number]     — hymnal number, null for Bà gasy free-title songs
 * [sections]   — ordered list; most hymns have one section, modulating pieces have several
 */
data class Score(
    val title: String,
    val collection: String? = null,
    val number: Int? = null,
    val sections: List<Section>,
)
