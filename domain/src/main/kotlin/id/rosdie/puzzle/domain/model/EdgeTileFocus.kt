package id.rosdie.puzzle.domain.model

/** Fokus tepi: ubin tepi yang sudah di rumah. */
object EdgeTileFocus {

    /** Benar bila sel ada di tepi papan. */
    fun isEdge(index: Int, size: Int): Boolean {
        if (size <= 0) return false
        val row = index / size
        val col = index % size
        return row == 0 || col == 0 || row == size - 1 || col == size - 1
    }

    /** Jumlah ubin tepi yang benar. */
    fun edgeCorrect(board: List<Int>, size: Int): Int =
        board.indices.count { isEdge(it, size) && board[it] == it + 1 }

    /** Total sel tepi papan. */
    fun edgeTotal(size: Int): Int =
        if (size <= 1) size.coerceAtLeast(0) else size * 4 - 4

    /** Persen tepi selesai. */
    fun edgePercent(board: List<Int>, size: Int): Int {
        val total = edgeTotal(size)
        if (total <= 0) return 0
        return edgeCorrect(board, size) * 100 / total
    }
}
