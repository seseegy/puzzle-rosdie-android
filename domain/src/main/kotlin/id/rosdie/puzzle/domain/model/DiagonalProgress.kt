package id.rosdie.puzzle.domain.model

/** Kemajuan diagonal: ubin pulang pada diagonal utama dan lawan. */
object DiagonalProgress {

    private fun isHomeCell(board: List<Int>, index: Int): Boolean =
        board[index] == index + 1 || (index == board.lastIndex && board[index] == 0)

    /** Persen sel diagonal utama yang pulang. */
    fun mainPercent(board: List<Int>, size: Int): Int {
        if (size <= 0 || board.size != size * size) return 0
        var home = 0
        for (i in 0 until size) {
            if (isHomeCell(board, i * size + i)) home++
        }
        return home * 100 / size
    }

    /** Persen sel diagonal lawan yang pulang. */
    fun antiPercent(board: List<Int>, size: Int): Int {
        if (size <= 0 || board.size != size * size) return 0
        var home = 0
        for (i in 0 until size) {
            if (isHomeCell(board, i * size + (size - 1 - i))) home++
        }
        return home * 100 / size
    }

    /** Benar bila dua diagonal penuh pulang. */
    fun bothComplete(board: List<Int>, size: Int): Boolean =
        mainPercent(board, size) == 100 && antiPercent(board, size) == 100
}
