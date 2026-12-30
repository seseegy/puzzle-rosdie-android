package id.rosdie.puzzle.domain.model

/** Penanda harian: tanda kalender dari selisih hari. */
object DailyMarkerPlan {
    fun marker(dayOffset: Int, solves: Int): String = when {
        solves > 0 -> "DONE"
        dayOffset == 0 -> "TODAY"
        dayOffset < 0 -> "MISS"
        else -> "FUTURE"
    }
    fun isPlayable(dayOffset: Int): Boolean = dayOffset <= 0
}
