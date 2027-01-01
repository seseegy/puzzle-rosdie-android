package id.rosdie.puzzle.domain.model

/** Pemanasan akhir pekan: hadiah selesai awal Sabtu. */
object WeekendWarmupPlan {
    fun reward(solves: Int): Int = (solves.coerceAtLeast(0) * 30).coerceAtMost(150)
    fun label(solves: Int): String = when { solves >= 5 -> "WARM"; solves >= 1 -> "STARTED"; else -> "READY" }
    fun remaining(solves: Int): Int = (5 - solves).coerceAtLeast(0)
}
