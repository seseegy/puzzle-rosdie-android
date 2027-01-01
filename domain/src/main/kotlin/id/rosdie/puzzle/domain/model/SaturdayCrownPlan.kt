package id.rosdie.puzzle.domain.model

/** Mahkota Sabtu: tingkat mahkota akhir pekan. */
object SaturdayCrownPlan {
    fun score(solves: Int, stars: Int): Int = solves.coerceAtLeast(0) * 25 + stars.coerceAtLeast(0) * 10
    fun label(solves: Int, stars: Int): String = when {
        score(solves, stars) >= 250 -> "GOLD"; score(solves, stars) >= 125 -> "SILVER"
        score(solves, stars) >= 50 -> "BRONZE"; else -> "NONE"
    }
}
