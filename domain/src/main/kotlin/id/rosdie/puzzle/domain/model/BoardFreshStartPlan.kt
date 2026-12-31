package id.rosdie.puzzle.domain.model

/** Papan awal segar: acakan dinilai dari jarak total. */
object BoardFreshStartPlan {
    fun score(totalDistance: Int, size: Int): Int =
        if (size <= 0) 0 else (totalDistance.coerceAtLeast(0) * 100 / (size * size)).coerceAtMost(100)
    fun label(totalDistance: Int, size: Int): String = when {
        score(totalDistance, size) >= 60 -> "FRESH"; score(totalDistance, size) >= 30 -> "MIXED"; else -> "EASY"
    }
}
