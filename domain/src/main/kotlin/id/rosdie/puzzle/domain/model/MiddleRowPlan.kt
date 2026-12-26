package id.rosdie.puzzle.domain.model

/** Baris tengah: ubin tengah yang sudah di rumah. */
object MiddleRowPlan {
    fun middleRow(size: Int): Int = if (size <= 0) -1 else size / 2
    fun homeCount(board: List<Int>, size: Int): Int {
        val row = middleRow(size); if (row < 0) return 0
        return (0 until size).count { col -> val i = row * size + col; i < board.size && board[i] == i + 1 }
    }
    fun percent(board: List<Int>, size: Int): Int = if (size <= 0) 0 else homeCount(board, size) * 100 / size
    fun isComplete(board: List<Int>, size: Int): Boolean = size > 0 && homeCount(board, size) == size
}
