package id.rosdie.puzzle.domain.model

/** Tabungan permata: permata jadi petunjuk gratis. */
object GemSaverPlan {
    fun freeHints(gems: Int): Int = (gems.coerceAtLeast(0) / 3).coerceAtMost(6)
    fun gemsLeft(gems: Int): Int = gems.coerceAtLeast(0) - freeHints(gems) * 3
}
