package id.rosdie.puzzle.domain.model

/** Hadiah permata: bintang dan deret jadi permata. */
object GemRewardPlan {
    fun gems(stars: Int, streak: Int): Int =
        stars.coerceIn(0, 3) * 2 + (streak.coerceAtLeast(0) / 3).coerceAtMost(5)
    fun label(gems: Int): String = when {
        gems >= 10 -> "RICH"; gems >= 5 -> "GOOD"; gems >= 1 -> "SOME"; else -> "NONE"
    }
}
