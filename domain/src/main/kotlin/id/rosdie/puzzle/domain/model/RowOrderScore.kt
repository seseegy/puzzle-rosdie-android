package id.rosdie.puzzle.domain.model

/** Skor urutan baris: baris naik penuh dari kiri ke kanan. */
object RowOrderScore {
    fun orderedRows(board: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        return (0 until size).count { row ->
            (0 until size - 1).all { col ->
                val i = row * size + col
                i + 1 < board.size && board[i] != 0 && board[i + 1] == board[i] + 1
            }
        }
    }
    fun points(board: List<Int>, size: Int): Int = orderedRows(board, size) * 50
}
