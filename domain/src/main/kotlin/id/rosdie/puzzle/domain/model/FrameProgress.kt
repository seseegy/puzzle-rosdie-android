package id.rosdie.puzzle.domain.model

/** Kemajuan bingkai: cincin luar papan selesai lebih dulu atau dalam dulu. */
object FrameProgress {

    private fun isHomeCell(board: List<Int>, index: Int): Boolean =
        board[index] == index + 1 || (index == board.lastIndex && board[index] == 0)

    private fun percentOf(board: List<Int>, size: Int, frame: Boolean): Int {
        if (size <= 0 || board.size != size * size) return 0
        var home = 0
        var cells = 0
        for (index in board.indices) {
            val row = index / size
            val col = index % size
            val isFrame = row == 0 || col == 0 || row == size - 1 || col == size - 1
            if (isFrame != frame) continue
            cells++
            if (isHomeCell(board, index)) home++
        }
        return if (cells == 0) 0 else home * 100 / cells
    }

    /** Persen sel bingkai luar yang pulang. */
    fun framePercent(board: List<Int>, size: Int): Int = percentOf(board, size, true)

    /** Persen sel bagian dalam yang pulang. */
    fun innerPercent(board: List<Int>, size: Int): Int = percentOf(board, size, false)

    /** Benar bila bingkai selesai sebelum bagian dalam. */
    fun frameFirst(board: List<Int>, size: Int): Boolean =
        framePercent(board, size) == 100 && innerPercent(board, size) < 100
}
