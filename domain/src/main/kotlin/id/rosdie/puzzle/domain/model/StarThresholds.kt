package id.rosdie.puzzle.domain.model

/** Ambang bintang: batas langkah bintang 3, 2, dan 1 dari langkah optimal. */
object StarThresholds {

    /** Batas langkah untuk bintang [stars] bila optimal [optimal]. */
    fun moveLimit(optimal: Int, stars: Int): Int {
        val safe = optimal.coerceAtLeast(1)
        return when (stars) {
            3 -> safe * 3 / 2
            2 -> safe * 5 / 2
            1 -> safe * 4
            else -> 0
        }
    }

    /** Bintang yang didapat dengan [moves] langkah. */
    fun starsFor(optimal: Int, moves: Int): Int = when {
        moves <= moveLimit(optimal, 3) -> 3
        moves <= moveLimit(optimal, 2) -> 2
        moves <= moveLimit(optimal, 1) -> 1
        else -> 0
    }

    /** Langkah kurang untuk naik satu bintang, 0 bila sudah bintang 3. */
    fun movesToNextStar(optimal: Int, moves: Int): Int {
        val stars = starsFor(optimal, moves)
        if (stars >= 3) return 0
        return moves - moveLimit(optimal, stars + 1)
    }
}
