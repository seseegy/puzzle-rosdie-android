package id.rosdie.puzzle.domain.model

/** Penguasaan tepi: ubin pinggir dan sudut yang sudah pulang. */
object EdgeMastery {

    private fun isHomeCell(board: List<Int>, index: Int): Boolean =
        board[index] == index + 1 || (index == board.lastIndex && board[index] == 0)

    private fun percentOf(board: List<Int>, size: Int, keep: (Int, Int) -> Boolean): Int {
        if (size <= 0 || board.size != size * size) return 0
        var home = 0
        var cells = 0
        for (index in board.indices) {
            val row = index / size
            val col = index % size
            if (!keep(row, col)) continue
            cells++
            if (isHomeCell(board, index)) home++
        }
        return if (cells == 0) 0 else home * 100 / cells
    }

    /** Persen sel tepi yang pulang. */
    fun edgePercent(board: List<Int>, size: Int): Int =
        percentOf(board, size) { row, col ->
            row == 0 || col == 0 || row == size - 1 || col == size - 1
        }

    /** Persen sel sudut yang pulang. */
    fun cornerPercent(board: List<Int>, size: Int): Int =
        percentOf(board, size) { row, col ->
            (row == 0 || row == size - 1) && (col == 0 || col == size - 1)
        }

    /** Sel tepi yang belum pulang. */
    fun edgeRemaining(board: List<Int>, size: Int): Int {
        if (size <= 0 || board.size != size * size) return 0
        var remaining = 0
        for (index in board.indices) {
            val row = index / size
            val col = index % size
            val edge = row == 0 || col == 0 || row == size - 1 || col == size - 1
            if (edge && !isHomeCell(board, index)) remaining++
        }
        return remaining
    }
}
