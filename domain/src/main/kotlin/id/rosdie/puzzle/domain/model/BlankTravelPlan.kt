package id.rosdie.puzzle.domain.model

/** Perjalanan kosong: jalan lawan jalan terpendek. */
object BlankTravelPlan {
    fun extra(traveled: Int, shortest: Int): Int = (traveled - shortest).coerceAtLeast(0)
    fun efficiency(traveled: Int, shortest: Int): Int =
        if (traveled <= 0) 0 else (shortest.coerceAtLeast(0) * 100 / traveled).coerceAtMost(100)
    fun label(traveled: Int, shortest: Int): String = when {
        efficiency(traveled, shortest) >= 90 -> "DIRECT"
        efficiency(traveled, shortest) >= 70 -> "NORMAL"; else -> "WANDERING"
    }
}
