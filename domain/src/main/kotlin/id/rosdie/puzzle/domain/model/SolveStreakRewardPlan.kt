package id.rosdie.puzzle.domain.model

/** Hadiah rentetan selesai: hadiah dari rentetan. */
object SolveStreakRewardPlan {
    fun reward(streak: Int): Int = (streak.coerceAtLeast(0) * streak.coerceAtLeast(0) * 5).coerceAtMost(500)
    fun label(streak: Int): String = when { streak >= 10 -> "FIRE"; streak >= 5 -> "HOT"; streak >= 2 -> "WARM"; else -> "NEW" }
}
