package id.rosdie.puzzle.domain.model

/** Bonus pasangan kolom: kolom selesai berurutan. */
object ColumnPairBonus {
    fun completeColumns(board: List<Int>, size: Int): List<Int> {
        if (size <= 0) return emptyList()
        return (0 until size).filter { col ->
            (0 until size).all { row -> val i = row * size + col; i < board.size && (board[i] == i + 1 || board[i] == 0) }
        }
    }
    fun pairs(board: List<Int>, size: Int): Int {
        val cols = completeColumns(board, size)
        return cols.count { it + 1 in cols }
    }
    fun points(board: List<Int>, size: Int): Int = pairs(board, size) * 80
}
