package id.rosdie.puzzle.domain.model

/** Kuat acakan: tingkat dari langkah acak lawan ukuran. */
object ShuffleStrengthPlan {
    fun level(moves: Int, size: Int): Int =
        if (size <= 0) 0 else (moves.coerceAtLeast(0) / (size * 10)).coerceAtMost(5)
    fun label(moves: Int, size: Int): String = when {
        level(moves, size) >= 4 -> "HARD"; level(moves, size) >= 2 -> "MIXED"; else -> "LIGHT"
    }
}
