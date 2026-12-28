package id.rosdie.puzzle.domain.model

/** Skor urutan kolom: kolom naik penuh dari atas ke bawah. */
object ColumnOrderScore {
    fun orderedColumns(board: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        return (0 until size).count { col ->
            (0 until size - 1).all { row ->
                val i = row * size + col
                i + size < board.size && board[i] != 0 && board[i + size] == board[i] + size
            }
        }
    }
    fun points(board: List<Int>, size: Int): Int = orderedColumns(board, size) * 50
}
