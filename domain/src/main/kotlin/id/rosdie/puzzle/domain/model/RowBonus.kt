package id.rosdie.puzzle.domain.model

/** Bonus baris: poin untuk tiap baris yang selesai. */
object RowBonus {

    const val POINTS_PER_ROW = 50

    /** Jumlah baris selesai pada papan. */
    fun completedRows(board: List<Int>, size: Int): Int {
        if (size <= 0 || board.size != size * size) return 0
        var rows = 0
        for (row in 0 until size) {
            var complete = true
            for (col in 0 until size) {
                val index = row * size + col
                val home = board[index] == index + 1 ||
                    (index == board.lastIndex && board[index] == 0)
                if (!home) complete = false
            }
            if (complete) rows++
        }
        return rows
    }

    /** Total bonus baris papan ini. */
    fun bonus(board: List<Int>, size: Int): Int =
        completedRows(board, size) * POINTS_PER_ROW

    /** Bonus baru saat baris selesai naik dari [before] ke [after]. */
    fun bonusForNewRows(before: Int, after: Int): Int =
        (after - before).coerceAtLeast(0) * POINTS_PER_ROW
}
