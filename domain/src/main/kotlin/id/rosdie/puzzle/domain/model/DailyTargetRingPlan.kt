package id.rosdie.puzzle.domain.model

/** Cincin target harian: derajat cincin kemajuan. */
object DailyTargetRingPlan {
    fun degrees(done: Int, target: Int): Int =
        if (target <= 0) 360 else (done.coerceAtLeast(0) * 360 / target).coerceAtMost(360)
    fun isFull(done: Int, target: Int): Boolean = degrees(done, target) >= 360
}
