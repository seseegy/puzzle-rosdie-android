package id.rosdie.puzzle.domain.model

/** Kemajuan bintang: tonggak total bintang. */
object StarProgressPlan {
    fun nextMilestone(stars: Int): Int = when {
        stars < 10 -> 10; stars < 25 -> 25; stars < 50 -> 50; stars < 100 -> 100; else -> stars + 50
    }
    fun remaining(stars: Int): Int = (nextMilestone(stars) - stars.coerceAtLeast(0)).coerceAtLeast(0)
    fun percent(stars: Int): Int = stars.coerceAtLeast(0) * 100 / nextMilestone(stars)
}
