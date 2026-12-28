package id.rosdie.puzzle.domain.model

/** Bonus deret harian: poin naik dengan hari berurutan. */
object DailyStreakBonus {
    fun bonus(days: Int): Int = (days.coerceAtLeast(0) * 10).coerceAtMost(200)
    fun label(days: Int): String = when {
        days >= 20 -> "LEGEND"; days >= 7 -> "STRONG"; days >= 3 -> "WARM"; else -> "START"
    }
    fun nextMilestone(days: Int): Int = when {
        days < 3 -> 3; days < 7 -> 7; days < 20 -> 20; else -> days
    }
}
