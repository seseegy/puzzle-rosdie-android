package id.rosdie.puzzle.domain.model

/** Pola gelombang: satu sel tiap kolom, naik turun. */
object WavePatternPlan {
    fun indices(size: Int): List<Int> {
        if (size <= 0) return emptyList()
        return (0 until size).map { col ->
            val row = if (col % 2 == 0) size / 2 else (size / 2 - 1).coerceAtLeast(0)
            row * size + col
        }
    }
    fun homeCount(board: List<Int>, size: Int): Int =
        indices(size).count { it < board.size && (board[it] == it + 1 || board[it] == 0) }
}
