package id.rosdie.puzzle.domain.model

/** Deret tanpa petunjuk: hadiah mandiri. */
object HintStreak {
    fun bonus(movesWithoutHint: Int): Int = movesWithoutHint.coerceAtLeast(0) * 5
    fun label(movesWithoutHint: Int): String = when {
        movesWithoutHint >= 50 -> "MASTER"; movesWithoutHint >= 25 -> "STRONG"; movesWithoutHint >= 10 -> "GOOD"; else -> "START"
    }
    fun nextMilestone(movesWithoutHint: Int): Int = when {
        movesWithoutHint < 10 -> 10; movesWithoutHint < 25 -> 25; movesWithoutHint < 50 -> 50; else -> movesWithoutHint
    }
}
