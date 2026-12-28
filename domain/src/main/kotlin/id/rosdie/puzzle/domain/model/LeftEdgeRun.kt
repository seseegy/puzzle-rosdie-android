package id.rosdie.puzzle.domain.model

/** Deret tepi kiri: ubin kolom awal yang sudah di rumah. */
object LeftEdgeRun {
    fun leftHome(board: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        return (0 until size).count { val i = it * size; i < board.size && board[i] == i + 1 }
    }
    fun percent(board: List<Int>, size: Int): Int = if (size <= 0) 0 else leftHome(board, size) * 100 / size
    fun isFullLeft(board: List<Int>, size: Int): Boolean = size > 0 && leftHome(board, size) == size
}
