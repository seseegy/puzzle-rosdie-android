package id.rosdie.puzzle.domain.model

/** Pasangan naik: ubin kanan sama dengan ubin kiri tambah satu. */
object AscendingPairsPlan {
    fun pairs(board: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        var count = 0
        for (row in 0 until size) for (col in 0 until size - 1) {
            val i = row * size + col
            if (i + 1 < board.size && board[i] != 0 && board[i + 1] == board[i] + 1) count++
        }
        return count
    }
    fun points(board: List<Int>, size: Int): Int = pairs(board, size) * 10
    fun isOrdered(board: List<Int>, size: Int): Boolean = size > 1 && pairs(board, size) >= size * (size - 1) - 1
}
