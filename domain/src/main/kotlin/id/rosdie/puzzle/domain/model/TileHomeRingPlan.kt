package id.rosdie.puzzle.domain.model

/** Cincin ubin rumah: persen ubin rumah. */
object TileHomeRingPlan {
    fun percent(home: Int, total: Int): Int =
        if (total <= 0) 0 else (home.coerceAtLeast(0) * 100 / total).coerceAtMost(100)
    fun label(home: Int, total: Int): String = when {
        percent(home, total) >= 100 -> "DONE"; percent(home, total) >= 50 -> "HALF"; else -> "EARLY"
    }
}
