package id.rosdie.puzzle.domain.model

/** Kemajuan lencana: selesai puzzle menuju lencana. */
object BadgeProgressPlan {
    fun badges(solves: Int): Int = (solves.coerceAtLeast(0) / 10).coerceAtMost(20)
    fun solvesToNext(solves: Int): Int = 10 - solves.coerceAtLeast(0) % 10
    fun percentToNext(solves: Int): Int = solves.coerceAtLeast(0) % 10 * 10
}
