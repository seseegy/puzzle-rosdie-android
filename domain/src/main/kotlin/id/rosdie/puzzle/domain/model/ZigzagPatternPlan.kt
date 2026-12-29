package id.rosdie.puzzle.domain.model

/** Pola zigzag: sel diagonal pendek tiap baris. */
object ZigzagPatternPlan {
    fun indices(size: Int): List<Int> {
        if (size <= 0) return emptyList()
        return (0 until size).map { row ->
            val col = if (row % 2 == 0) row % size else size - 1 - (row % size)
            row * size + col
        }
    }
    fun homeCount(board: List<Int>, size: Int): Int =
        indices(size).count { it < board.size && (board[it] == it + 1 || board[it] == 0) }
    fun points(board: List<Int>, size: Int): Int = homeCount(board, size) * 20
}
