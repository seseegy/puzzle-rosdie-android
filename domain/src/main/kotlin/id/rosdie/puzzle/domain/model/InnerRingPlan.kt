package id.rosdie.puzzle.domain.model

/** Cincin dalam: ubin tengah papan besar. */
object InnerRingPlan {
    fun innerIndices(size: Int): List<Int> {
        if (size < 4) return emptyList()
        val out = mutableListOf<Int>()
        for (row in 1 until size - 1) for (col in 1 until size - 1) out.add(row * size + col)
        return out
    }
    fun homeCount(board: List<Int>, size: Int): Int =
        innerIndices(size).count { it < board.size && board[it] == it + 1 }
    fun percent(board: List<Int>, size: Int): Int {
        val total = innerIndices(size).size
        return if (total == 0) 0 else homeCount(board, size) * 100 / total
    }
    fun isComplete(board: List<Int>, size: Int): Boolean =
        innerIndices(size).isNotEmpty() && percent(board, size) == 100
}
