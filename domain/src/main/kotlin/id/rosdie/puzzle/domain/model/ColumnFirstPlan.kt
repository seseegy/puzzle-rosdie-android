package id.rosdie.puzzle.domain.model

/** Kolom dulu: kolom pertama yang selesai. */
object ColumnFirstPlan {
    fun homeCount(board: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        return (0 until size).count { row -> val i = row * size; i < board.size && board[i] == i + 1 }
    }
    fun percent(board: List<Int>, size: Int): Int =
        if (size <= 0) 0 else homeCount(board, size) * 100 / size
    fun isComplete(board: List<Int>, size: Int): Boolean = size > 0 && homeCount(board, size) == size
}
