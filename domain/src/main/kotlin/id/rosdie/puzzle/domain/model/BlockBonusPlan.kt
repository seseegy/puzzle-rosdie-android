package id.rosdie.puzzle.domain.model

/** Bonus blok: blok 2x2 dengan semua ubin di rumah. */
object BlockBonusPlan {
    fun fullBlocks(board: List<Int>, size: Int): Int {
        if (size < 2) return 0
        var count = 0
        for (row in 0 until size - 1) for (col in 0 until size - 1) {
            val cells = listOf(row * size + col, row * size + col + 1, (row + 1) * size + col, (row + 1) * size + col + 1)
            if (cells.all { it < board.size && (board[it] == it + 1 || board[it] == 0) }) count++
        }
        return count
    }
    fun points(board: List<Int>, size: Int): Int = fullBlocks(board, size) * 60
}
