package id.rosdie.puzzle.domain.model

/** Urutan ular: baris berganti arah. */
object SnakeOrderPlan {
    fun positions(size: Int): List<Int> {
        if (size <= 0) return emptyList()
        val out = mutableListOf<Int>()
        for (row in 0 until size) {
            val cols = if (row % 2 == 0) (0 until size).toList() else (size - 1 downTo 0).toList()
            for (col in cols) out.add(row * size + col)
        }
        return out
    }
    fun homeCount(board: List<Int>, size: Int): Int =
        positions(size).count { it < board.size && board[it] == it + 1 }
    fun isComplete(board: List<Int>, size: Int): Boolean =
        size > 0 && homeCount(board, size) == size * size - 1
}
