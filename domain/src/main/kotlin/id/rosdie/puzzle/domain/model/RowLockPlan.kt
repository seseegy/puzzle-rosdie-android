package id.rosdie.puzzle.domain.model

/** Kunci baris: baris yang semua ubinnya di rumah siap dikunci. */
object RowLockPlan {

    /** Benar bila semua ubin baris [row] sudah di rumah. */
    fun isRowComplete(board: List<Int>, size: Int, row: Int): Boolean {
        if (size <= 0 || row < 0 || row >= size) return false
        for (col in 0 until size) {
            val index = row * size + col
            if (index >= board.size || board[index] != index + 1) return false
        }
        return true
    }

    /** Daftar baris lengkap yang siap dikunci. */
    fun lockableRows(board: List<Int>, size: Int): List<Int> =
        (0 until size.coerceAtLeast(0)).filter { isRowComplete(board, size, it) }

    /** Poin kunci: 50 per baris lengkap. */
    fun lockPoints(board: List<Int>, size: Int): Int =
        lockableRows(board, size).size * 50
}
