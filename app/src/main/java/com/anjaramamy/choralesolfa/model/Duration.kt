package com.anjaramamy.choralesolfa.model

/**
 * Duration expressed as a fraction of one beat (denominator is always 1, 2, or 4).
 *
 * Common values from sol-fa rhythm notation:
 *   FULL        = one full beat
 *   HALF        = `.` splits the beat in two
 *   QUARTER     = `,` quarter-beat division
 *   THREE_QUARTER = `.,` dotted rhythm (¾ then ¼)
 */
enum class Duration(val numerator: Int, val denominator: Int) {
    QUARTER(1, 4),
    HALF(1, 2),
    THREE_QUARTER(3, 4),
    FULL(1, 1);

    val beats: Float get() = numerator.toFloat() / denominator
}
