package id.rosdie.puzzle.domain.model

/** Kemajuan kuadran: ubin benar di empat bagian papan. */
object QuadrantProgress {

    /** Nomor kuadran sel: 0 kiri atas, 1 kanan atas, 2 kiri bawah, 3 kanan bawah. */
    fun quadrantOf(index: Int, size: Int): Int {
        if (size <= 0) return -1
        val row = index / size
        val col = index % size
        val top = row < size / 2
        val left = col < size / 2
        return when {
            top && left -> 0
            top -> 1
            left -> 2
            else -> 3
        }
    }

    /** Ubin benar pada kuadran [quadrant]. */
    fun correctIn(board: List<Int>, size: Int, quadrant: Int): Int =
        board.indices.count { quadrantOf(it, size) == quadrant && board[it] == it + 1 }

    /** Kuadran paling maju. */
    fun bestQuadrant(board: List<Int>, size: Int): Int =
        (0..3).maxByOrNull { correctIn(board, size, it) } ?: -1
}
