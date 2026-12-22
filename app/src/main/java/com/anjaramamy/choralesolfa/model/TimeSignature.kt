package com.anjaramamy.choralesolfa.model

/** Time signature written after the key: 2/4, 3/4, 4/4, 6/4, 9/4. */
data class TimeSignature(val numerator: Int, val denominator: Int) {
    companion object {
        val TWO_FOUR = TimeSignature(2, 4)
        val THREE_FOUR = TimeSignature(3, 4)
        val FOUR_FOUR = TimeSignature(4, 4)
        val SIX_FOUR = TimeSignature(6, 4)
        val NINE_FOUR = TimeSignature(9, 4)
    }
}
