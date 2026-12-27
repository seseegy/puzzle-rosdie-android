package id.rosdie.puzzle.domain.model

/** Peringkat petunjuk: mutu petunjuk solver. */
object SolverHintRank {
    fun rank(quality: Int): String = when {
        quality >= 90 -> "BEST"; quality >= 70 -> "GOOD"; quality >= 40 -> "OK"; else -> "WEAK"
    }
    fun stars(quality: Int): Int = (quality.coerceIn(0, 100) / 20).coerceAtMost(5)
    fun isBest(quality: Int): Boolean = quality >= 90
}
