package id.rosdie.puzzle.domain.model

/** Hadiah deret menang: poin dari deret menang. */
object WinStreakReward {
    fun reward(streak: Int): Int = (streak.coerceAtLeast(0) * 25).coerceAtMost(250)
    fun label(streak: Int): String = when {
        streak >= 10 -> "ON_FIRE"; streak >= 5 -> "HOT"; streak >= 2 -> "WARM"; else -> "START"
    }
    fun nextMilestone(streak: Int): Int = when {
        streak < 2 -> 2; streak < 5 -> 5; streak < 10 -> 10; else -> streak
    }
}
