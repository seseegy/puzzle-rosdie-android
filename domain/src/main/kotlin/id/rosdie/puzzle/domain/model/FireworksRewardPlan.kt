package id.rosdie.puzzle.domain.model

/** Hadiah kembang api: bintang jadi jumlah ledakan. */
object FireworksRewardPlan {
    fun bursts(stars: Int): Int = (stars.coerceAtLeast(0) / 3).coerceAtMost(20)
    fun colors(stars: Int): Int = (1 + bursts(stars) / 5).coerceAtMost(5)
    fun label(stars: Int): String = when {
        bursts(stars) >= 15 -> "GRAND"; bursts(stars) >= 5 -> "BRIGHT"; bursts(stars) >= 1 -> "SPARK"; else -> "NONE"
    }
}
