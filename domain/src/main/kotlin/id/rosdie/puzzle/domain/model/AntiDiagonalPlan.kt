package id.rosdie.puzzle.domain.model

/** Diagonal balik: ubin dari kanan atas ke kiri bawah. */
object AntiDiagonalPlan {
    fun homeCount(board: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        return (0 until size).count { val i = it * size + (size - 1 - it); i < board.size && board[i] == i + 1 }
    }
    fun points(board: List<Int>, size: Int): Int = homeCount(board, size) * 40
    fun isComplete(board: List<Int>, size: Int): Boolean = size > 0 && homeCount(board, size) == size
}
