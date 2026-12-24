package id.rosdie.puzzle.domain.model

/** Kemajuan tengah: ubin bukan tepi yang sudah di rumah. */
object CenterProgress {

    /** Indeks sel tengah (bukan tepi) pada papan [size]. */
    fun centerCells(size: Int): List<Int> {
        if (size < 3) return emptyList()
        val result = mutableListOf<Int>()
        for (row in 1 until size - 1) {
            for (col in 1 until size - 1) {
                result.add(row * size + col)
            }
        }
        return result
    }

    /** Jumlah ubin tengah yang benar. */
    fun correctCenter(board: List<Int>, size: Int): Int =
        centerCells(size).count { it < board.size && board[it] == it + 1 }

    /** Persen ubin tengah yang benar, 0 sampai 100. */
    fun percent(board: List<Int>, size: Int): Int {
        val cells = centerCells(size)
        if (cells.isEmpty()) return 100
        return correctCenter(board, size) * 100 / cells.size
    }
}
