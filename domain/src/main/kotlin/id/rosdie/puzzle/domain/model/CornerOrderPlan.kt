package id.rosdie.puzzle.domain.model

/** Urutan sudut: sudut yang sudah di rumah. */
object CornerOrderPlan {
    fun homeCorners(board: List<Int>, size: Int): List<Int> {
        if (size <= 0) return emptyList()
        val idx = listOf(0, size - 1, size * (size - 1), size * size - 1).distinct()
        return idx.filter { it < board.size && (board[it] == it + 1 || (it == size * size - 1 && board[it] == 0)) }
    }
    fun remaining(board: List<Int>, size: Int): Int = 4 - homeCorners(board, size).size.coerceAtMost(4)
    fun points(board: List<Int>, size: Int): Int = homeCorners(board, size).size * 40
    fun isComplete(board: List<Int>, size: Int): Boolean = homeCorners(board, size).size == 4
}
