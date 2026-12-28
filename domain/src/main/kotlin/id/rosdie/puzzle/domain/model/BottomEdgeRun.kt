package id.rosdie.puzzle.domain.model

/** Deret tepi bawah: ubin baris akhir yang sudah di rumah. */
object BottomEdgeRun {
    fun bottomHome(board: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        val start = (size - 1) * size
        return (0 until size).count { val i = start + it; i < board.size && (board[i] == i + 1 || board[i] == 0) }
    }
    fun points(board: List<Int>, size: Int): Int = bottomHome(board, size) * 30
    fun isFullBottom(board: List<Int>, size: Int): Boolean = size > 0 && bottomHome(board, size) == size
}
