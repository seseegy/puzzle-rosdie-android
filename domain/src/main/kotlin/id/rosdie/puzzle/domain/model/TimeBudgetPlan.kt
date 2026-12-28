package id.rosdie.puzzle.domain.model

/** Anggaran waktu: batas detik wajar per ukuran papan. */
object TimeBudgetPlan {
    fun budgetSeconds(size: Int): Int = when {
        size <= 2 -> 60; size == 3 -> 180; size == 4 -> 420; size == 5 -> 720; else -> 1080
    }
    fun remaining(size: Int, usedSeconds: Int): Int =
        (budgetSeconds(size) - usedSeconds.coerceAtLeast(0)).coerceAtLeast(0)
    fun percentUsed(size: Int, usedSeconds: Int): Int =
        usedSeconds.coerceAtLeast(0) * 100 / budgetSeconds(size)
}
