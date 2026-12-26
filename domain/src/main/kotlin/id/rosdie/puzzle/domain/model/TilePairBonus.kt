package id.rosdie.puzzle.domain.model

/** Bonus pasangan: ubin benar yang bersebelahan mendatar. */
object TilePairBonus {
    fun pairs(board: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        var count = 0
        for (row in 0 until size) for (col in 0 until size - 1) {
            val i = row * size + col
            if (i + 1 < board.size && board[i] == i + 1 && board[i + 1] == i + 2) count++
        }
        return count
    }
    fun points(board: List<Int>, size: Int): Int = pairs(board, size) * 20
    fun hasPair(board: List<Int>, size: Int): Boolean = pairs(board, size) > 0
}
