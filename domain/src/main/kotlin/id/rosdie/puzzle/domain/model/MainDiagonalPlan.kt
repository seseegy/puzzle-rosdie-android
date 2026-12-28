package id.rosdie.puzzle.domain.model

/** Diagonal utama: ubin dari kiri atas ke kanan bawah. */
object MainDiagonalPlan {
    fun homeCount(board: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        return (0 until size).count { val i = it * size + it; i < board.size && (board[i] == i + 1 || board[i] == 0) }
    }
    fun percent(board: List<Int>, size: Int): Int = if (size <= 0) 0 else homeCount(board, size) * 100 / size
    fun isComplete(board: List<Int>, size: Int): Boolean = size > 0 && homeCount(board, size) == size
}
