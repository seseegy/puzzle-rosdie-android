package id.rosdie.puzzle.domain.model

/** Pola X: gabungan dua diagonal papan. */
object XPatternPlan {
    fun xIndices(size: Int): List<Int> {
        if (size <= 0) return emptyList()
        val out = mutableSetOf<Int>()
        for (i in 0 until size) { out.add(i * size + i); out.add(i * size + (size - 1 - i)) }
        return out.sorted()
    }
    fun homeCount(board: List<Int>, size: Int): Int =
        xIndices(size).count { it < board.size && (board[it] == it + 1 || board[it] == 0) }
    fun isComplete(board: List<Int>, size: Int): Boolean =
        xIndices(size).isNotEmpty() && homeCount(board, size) == xIndices(size).size
}
