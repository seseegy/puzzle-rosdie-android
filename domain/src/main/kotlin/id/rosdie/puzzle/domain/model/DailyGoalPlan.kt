package id.rosdie.puzzle.domain.model

/** Target harian: jumlah selesai yang dituju hari ini. */
object DailyGoalPlan {
    fun target(dayOfWeek: Int): Int = if (dayOfWeek in 6..7) 5 else 3
    fun remaining(dayOfWeek: Int, done: Int): Int = (target(dayOfWeek) - done.coerceAtLeast(0)).coerceAtLeast(0)
    fun isMet(dayOfWeek: Int, done: Int): Boolean = done >= target(dayOfWeek)
    fun percent(dayOfWeek: Int, done: Int): Int = (done.coerceAtLeast(0) * 100 / target(dayOfWeek)).coerceAtMost(100)
}
