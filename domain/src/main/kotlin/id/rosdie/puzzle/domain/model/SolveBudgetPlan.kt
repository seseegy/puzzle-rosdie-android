package id.rosdie.puzzle.domain.model

/** Anggaran langkah: batas langkah wajar per ukuran papan. */
object SolveBudgetPlan {
    fun budget(size: Int): Int = when {
        size <= 2 -> 12; size == 3 -> 60; size == 4 -> 140; size == 5 -> 260; else -> 420
    }
    fun remaining(size: Int, moves: Int): Int = (budget(size) - moves.coerceAtLeast(0)).coerceAtLeast(0)
    fun isOver(size: Int, moves: Int): Boolean = moves > budget(size)
    fun label(size: Int, moves: Int): String = when {
        isOver(size, moves) -> "OVER"; remaining(size, moves) <= 10 -> "TIGHT"; else -> "OK"
    }
}
