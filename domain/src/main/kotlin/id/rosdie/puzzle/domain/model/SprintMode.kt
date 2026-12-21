package id.rosdie.puzzle.domain.model

/** Mode sprint: selesaikan papan di bawah batas gerakan. */
object SprintMode {

    /** Batas gerakan sprint per ukuran grid. */
    fun moveLimit(size: Int): Int = when (size) {
        2 -> 12
        3 -> 45
        4 -> 110
        5 -> 220
        6 -> 380
        else -> 110
    }

    /** Sisa gerakan sprint. */
    fun remaining(size: Int, moves: Int): Int = maxOf(0, moveLimit(size) - moves)

    /** Benar bila sprint gagal karena gerakan habis sebelum selesai. */
    fun failed(size: Int, moves: Int, solved: Boolean): Boolean =
        !solved && moves >= moveLimit(size)

    /** Peringkat sprint dari sisa gerakan: 3 bintang untuk sisa besar. */
    fun stars(size: Int, moves: Int, solved: Boolean): Int {
        if (!solved) return 0
        val left = remaining(size, moves).toFloat() / moveLimit(size)
        return when {
            left >= 0.4f -> 3
            left >= 0.2f -> 2
            else -> 1
        }
    }
}
