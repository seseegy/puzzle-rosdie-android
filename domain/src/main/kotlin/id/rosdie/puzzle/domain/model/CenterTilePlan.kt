package id.rosdie.puzzle.domain.model

/** Ubin tengah: sel bukan tepi dan keadaannya. */
object CenterTilePlan {

    /** Benar bila sel ada di tengah, bukan tepi. */
    fun isCenter(index: Int, size: Int): Boolean {
        if (size <= 2) return false
        val row = index / size
        val col = index % size
        return row in 1 until size - 1 && col in 1 until size - 1
    }

    /** Daftar indeks tengah. */
    fun centerCells(size: Int): List<Int> =
        (0 until size * size).filter { isCenter(it, size) }

    /** Ubin tengah yang benar. */
    fun centerCorrect(board: List<Int>, size: Int): Int =
        centerCells(size).count { it < board.size && board[it] == it + 1 }

    /** Benar bila semua tengah selesai. */
    fun isCenterDone(board: List<Int>, size: Int): Boolean {
        val cells = centerCells(size)
        return cells.isNotEmpty() && centerCorrect(board, size) == cells.size
    }
}
