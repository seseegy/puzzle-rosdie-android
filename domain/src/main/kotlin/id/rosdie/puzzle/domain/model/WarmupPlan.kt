package id.rosdie.puzzle.domain.model

/** Rencana pemanasan: ukuran papan naik bertahap ke target. */
object WarmupPlan {

    /** Daftar ukuran papan pemanasan menuju [target]. */
    fun sizes(target: Int): List<Int> {
        val safe = target.coerceIn(2, 6)
        return (2..safe).toList()
    }

    /** Jumlah papan pemanasan sebelum target. */
    fun warmupCount(target: Int): Int = (sizes(target).size - 1).coerceAtLeast(0)

    /** Perkiraan total langkah pemanasan. */
    fun estimatedMoves(target: Int): Int =
        sizes(target).dropLast(1).sumOf { it * it * 2 }
}
