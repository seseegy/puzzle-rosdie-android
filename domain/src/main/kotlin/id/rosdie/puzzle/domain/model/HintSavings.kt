package id.rosdie.puzzle.domain.model

/** Hemat petunjuk: poin bonus untuk petunjuk yang tidak dipakai. */
object HintSavings {

    /** Bonus poin dari petunjuk tersisa. */
    fun bonus(hintsLeft: Int, hintsTotal: Int): Int {
        val left = hintsLeft.coerceIn(0, hintsTotal.coerceAtLeast(0))
        return left * 25
    }

    /** Benar bila tidak ada petunjuk dipakai. */
    fun noHintUsed(hintsLeft: Int, hintsTotal: Int): Boolean =
        hintsTotal > 0 && hintsLeft >= hintsTotal

    /** Label hemat petunjuk. */
    fun label(hintsLeft: Int, hintsTotal: Int): String = when {
        noHintUsed(hintsLeft, hintsTotal) -> "PURE"
        hintsLeft > 0 -> "SAVER"
        else -> "SPENDER"
    }
}
