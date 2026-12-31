package id.rosdie.puzzle.domain.model

/** Ledakan bintang: bintang menang jadi ledakan kecil. */
object StarBurstPlan {
    fun particles(stars: Int): Int = when (stars.coerceIn(0, 3)) { 3 -> 60; 2 -> 40; 1 -> 20; else -> 0 }
    fun rings(stars: Int): Int = stars.coerceIn(0, 3)
}
