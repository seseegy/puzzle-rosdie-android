package id.rosdie.puzzle.domain.model

/** Deret tepi kanan: ubin kolom akhir yang sudah di rumah. */
object RightEdgeRun {
    fun rightHome(board: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        return (0 until size).count { val i = it * size + size - 1; i < board.size && (board[i] == i + 1 || board[i] == 0) }
    }
    fun points(board: List<Int>, size: Int): Int = rightHome(board, size) * 30
    fun remaining(board: List<Int>, size: Int): Int = (size - rightHome(board, size)).coerceAtLeast(0)
}
