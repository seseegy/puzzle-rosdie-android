package id.rosdie.puzzle.domain.model

/** Blok ubin: empat sel blok yang sudah di rumah. */
object TileBlockPlan {
    fun indices(size: Int, topLeft: Int): List<Int> {
        if (size < 2 || topLeft < 0) return emptyList()
        val row = topLeft / size; val col = topLeft % size
        if (row >= size - 1 || col >= size - 1) return emptyList()
        return listOf(topLeft, topLeft + 1, topLeft + size, topLeft + size + 1)
    }
    fun homeCount(board: List<Int>, size: Int, topLeft: Int): Int =
        indices(size, topLeft).count { it < board.size && (board[it] == it + 1 || board[it] == 0) }
    fun isComplete(board: List<Int>, size: Int, topLeft: Int): Boolean =
        indices(size, topLeft).size == 4 && homeCount(board, size, topLeft) == 4
}
