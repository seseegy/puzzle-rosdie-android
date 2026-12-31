package id.rosdie.puzzle.domain.model

/** Hadiah petunjuk: bintang jadi petunjuk gratis. */
object HintGiftPlan {
    fun freeHints(stars: Int): Int = (stars.coerceAtLeast(0) / 10).coerceAtMost(5)
    fun starsToNext(stars: Int): Int = if (freeHints(stars) >= 5) 0 else 10 - stars.coerceAtLeast(0) % 10
}
