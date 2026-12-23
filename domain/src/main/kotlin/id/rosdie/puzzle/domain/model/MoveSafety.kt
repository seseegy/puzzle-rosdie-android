package id.rosdie.puzzle.domain.model

/** Langkah aman: jangan rusak baris yang sudah selesai. */
object MoveSafety {

    /** Jumlah baris yang semua selnya pulang. */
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

    /** Benar bila ubin di [tileIndex] menempel kotak kosong. */
    fun isAdjacentToBlank(board: List<Int>, size: Int, tileIndex: Int): Boolean {
        if (size <= 0 || tileIndex !in board.indices) return false
        val blank = board.indexOf(0)
        if (blank < 0) return false
        val rowDiff = tileIndex / size - blank / size
        val colDiff = tileIndex % size - blank % size
        val absRow = if (rowDiff < 0) -rowDiff else rowDiff
        val absCol = if (colDiff < 0) -colDiff else colDiff
        return absRow + absCol == 1
    }

    /** Benar bila langkah ini tidak merusak baris selesai. */
    fun isSafeMove(board: List<Int>, size: Int, tileIndex: Int): Boolean {
        if (!isAdjacentToBlank(board, size, tileIndex)) return false
        val tile = board[tileIndex]
        if (tile != tileIndex + 1) return true
        val row = tileIndex / size
        for (col in 0 until size) {
            val index = row * size + col
            val home = board[index] == index + 1 ||
                (index == board.lastIndex && board[index] == 0)
            if (!home) return true
        }
        return false
    }
}
