package id.rosdie.puzzle.domain.model

/** Kolektor lencana: kemajuan koleksi. */
object BadgeCollectorPlan {
    fun percent(owned: Int, total: Int): Int =
        if (total <= 0) 0 else owned.coerceIn(0, total) * 100 / total
    fun label(owned: Int): String = when {
        owned >= 50 -> "LEGEND"; owned >= 25 -> "COLLECTOR"; owned >= 10 -> "HUNTER"; else -> "STARTER"
    }
    fun remaining(owned: Int, total: Int): Int = (total - owned).coerceAtLeast(0)
    fun isComplete(owned: Int, total: Int): Boolean = total > 0 && owned >= total
}
