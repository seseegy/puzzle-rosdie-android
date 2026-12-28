package id.rosdie.puzzle.domain.model

/** Pasangan sudut: dua sudut bersebelahan yang sudah di rumah. */
object CornerPairPlan {
    fun homeCorners(board: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        val corners = listOf(0, size - 1, (size - 1) * size, size * size - 1).distinct()
        return corners.count { it < board.size && (board[it] == it + 1 || board[it] == 0) }
    }
    fun pairs(board: List<Int>, size: Int): Int = homeCorners(board, size) / 2
    fun points(board: List<Int>, size: Int): Int = pairs(board, size) * 70
}
