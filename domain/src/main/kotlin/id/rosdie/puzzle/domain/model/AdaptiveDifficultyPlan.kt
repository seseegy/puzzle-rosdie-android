package id.rosdie.puzzle.domain.model

/** Sulit menyesuaikan: rentetan menang naikkan ukuran. */
object AdaptiveDifficultyPlan {
    fun nextSize(currentSize: Int, winStreak: Int, loseStreak: Int): Int = when {
        winStreak >= 3 -> (currentSize + 1).coerceAtMost(6)
        loseStreak >= 3 -> (currentSize - 1).coerceAtLeast(2)
        else -> currentSize.coerceIn(2, 6)
    }
    fun label(currentSize: Int, winStreak: Int, loseStreak: Int): String = when {
        nextSize(currentSize, winStreak, loseStreak) > currentSize -> "UP"
        nextSize(currentSize, winStreak, loseStreak) < currentSize -> "DOWN"
        else -> "SAME"
    }
}
