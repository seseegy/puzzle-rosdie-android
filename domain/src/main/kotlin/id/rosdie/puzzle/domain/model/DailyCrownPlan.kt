package id.rosdie.puzzle.domain.model

/** Mahkota harian: tingkat mahkota hari ini. */
object DailyCrownPlan {
    fun score(solves: Int, stars: Int): Int = solves.coerceAtLeast(0) * 20 + stars.coerceAtLeast(0) * 10
    fun label(solves: Int, stars: Int): String = when {
        score(solves, stars) >= 200 -> "GOLD"; score(solves, stars) >= 100 -> "SILVER"
        score(solves, stars) >= 40 -> "BRONZE"; else -> "NONE"
    }
}
