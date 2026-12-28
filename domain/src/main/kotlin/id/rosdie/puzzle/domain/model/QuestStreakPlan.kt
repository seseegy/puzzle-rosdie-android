package id.rosdie.puzzle.domain.model

/** Deret misi: hari berurutan dengan misi selesai. */
object QuestStreakPlan {
    fun bonus(days: Int): Int = (days.coerceAtLeast(0) * 15).coerceAtMost(150)
    fun label(days: Int): String = when {
        days >= 10 -> "MASTER"; days >= 5 -> "PRO"; days >= 2 -> "GOING"; else -> "START"
    }
    fun nextMilestone(days: Int): Int = when {
        days < 2 -> 2; days < 5 -> 5; days < 10 -> 10; else -> days
    }
}
