package id.rosdie.puzzle.domain.model

/** Deret tepi: ubin baris atas yang sudah di rumah. */
object EdgeRunPlan {
    fun topHome(board: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        return (0 until size).count { it < board.size && board[it] == it + 1 }
    }
    fun points(board: List<Int>, size: Int): Int = topHome(board, size) * 30
    fun isFullTop(board: List<Int>, size: Int): Boolean = size > 0 && topHome(board, size) == size
    fun remaining(board: List<Int>, size: Int): Int = (size - topHome(board, size)).coerceAtLeast(0)
}
