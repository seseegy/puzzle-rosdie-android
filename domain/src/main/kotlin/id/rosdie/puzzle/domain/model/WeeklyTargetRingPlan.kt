package id.rosdie.puzzle.domain.model

/** Cincin target mingguan: persen dan sisa target. */
object WeeklyTargetRingPlan {
    fun percent(done: Int, target: Int): Int =
        if (target <= 0) 100 else (done.coerceAtLeast(0) * 100 / target).coerceAtMost(100)
    fun remaining(done: Int, target: Int): Int = (target - done).coerceAtLeast(0)
}
