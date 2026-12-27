package id.rosdie.puzzle.domain.model

/** Cakupan papan: sel yang sudah dikunjungi. */
object BoardCoveragePlan {
    fun percent(visited: Int, total: Int): Int =
        if (total <= 0) 0 else visited.coerceIn(0, total) * 100 / total
    fun remaining(visited: Int, total: Int): Int = (total - visited).coerceAtLeast(0)
    fun label(visited: Int, total: Int): String = when {
        percent(visited, total) >= 90 -> "EXPLORED"; percent(visited, total) >= 50 -> "HALF"
        percent(visited, total) > 0 -> "STARTED"; else -> "NEW"
    }
}
