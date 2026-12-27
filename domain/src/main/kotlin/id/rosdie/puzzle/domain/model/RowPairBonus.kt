package id.rosdie.puzzle.domain.model

/** Bonus pasangan baris: baris selesai berurutan. */
object RowPairBonus {
    fun completeRows(board: List<Int>, size: Int): List<Int> {
        if (size <= 0) return emptyList()
        return (0 until size).filter { row ->
            (0 until size).all { col -> val i = row * size + col; i < board.size && (board[i] == i + 1 || board[i] == 0) }
        }
    }
    fun pairs(board: List<Int>, size: Int): Int {
        val rows = completeRows(board, size)
        return rows.count { it + 1 in rows }
    }
    fun points(board: List<Int>, size: Int): Int = pairs(board, size) * 80
}
