package id.rosdie.puzzle.domain.model

/** Lawan adaptif: menang sering menaikkan tingkat, kalah sering menurunkan. */
object AdaptiveRival {

    /** Tingkat lawan berikutnya, 1 sampai 10. */
    fun nextLevel(winRatePercent: Int, currentLevel: Int): Int {
        val level = currentLevel.coerceIn(1, 10)
        return when {
            winRatePercent > 70 -> (level + 1).coerceAtMost(10)
            winRatePercent < 40 -> (level - 1).coerceAtLeast(1)
            else -> level
        }
    }

    /** Jeda langkah lawan dalam milidetik. Tingkat tinggi lebih cepat. */
    fun moveIntervalMs(level: Int): Int =
        (1200 - level.coerceIn(1, 10) * 80).coerceAtLeast(400)

    /** Label kekuatan lawan. */
    fun label(level: Int): String = when {
        level >= 8 -> "master"
        level >= 5 -> "strong"
        level >= 3 -> "fair"
        else -> "easy"
    }
}
