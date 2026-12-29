package id.rosdie.puzzle.domain.model

/** Target mingguan: jumlah selesai yang dituju minggu ini. */
object WeeklyGoalPlan {
    fun target(level: Int): Int = 10 + level.coerceAtLeast(0) * 2
    fun remaining(level: Int, done: Int): Int = (target(level) - done.coerceAtLeast(0)).coerceAtLeast(0)
    fun label(level: Int, done: Int): String = when {
        done >= target(level) -> "DONE"; done * 2 >= target(level) -> "HALF"; else -> "START"
    }
}
