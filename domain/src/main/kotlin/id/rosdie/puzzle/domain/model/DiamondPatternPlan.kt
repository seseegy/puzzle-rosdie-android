package id.rosdie.puzzle.domain.model

/** Pola berlian: sel tengah tiap tepi plus pusat papan. */
object DiamondPatternPlan {
    fun indices(size: Int): List<Int> {
        if (size < 3) return emptyList()
        val mid = size / 2
        return listOf(mid, mid * size, mid * size + mid, mid * size + size - 1, (size - 1) * size + mid).distinct().sorted()
    }
    fun homeCount(board: List<Int>, size: Int): Int =
        indices(size).count { it < board.size && (board[it] == it + 1 || board[it] == 0) }
    fun points(board: List<Int>, size: Int): Int = homeCount(board, size) * 25
}
