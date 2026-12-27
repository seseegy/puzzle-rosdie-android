package id.rosdie.puzzle.domain.model

/** Deret bersih: gerakan tanpa kesalahan. */
object CleanStreakPlan {
    fun bonus(streak: Int): Int = streak.coerceAtLeast(0) * 6
    fun label(streak: Int): String = when {
        streak >= 30 -> "FLAWLESS"; streak >= 15 -> "SHARP"; streak >= 5 -> "CLEAN"; else -> "START"
    }
    fun nextMilestone(streak: Int): Int = when {
        streak < 5 -> 5; streak < 15 -> 15; streak < 30 -> 30; else -> streak
    }
}
