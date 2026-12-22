package id.rosdie.puzzle.domain.model

/** Mode gravitasi: ubin di atas ruang kosong jatuh ke bawah. */
object GravityMode {

    /** Terapkan gravitasi: tiap kolom dipadatkan ke bawah, kosong naik ke atas. */
    fun apply(board: List<Int>, size: Int): List<Int> {
        if (size <= 0 || board.size != size * size) return board
        val out = MutableList(board.size) { 0 }
        for (c in 0 until size) {
            val column = (0 until size).map { r -> board[r * size + c] }.filter { it != 0 }
            val startRow = size - column.size
            for ((i, tile) in column.withIndex()) {
                out[(startRow + i) * size + c] = tile
            }
        }
        return out
    }

    /** Jumlah ubin yang berpindah karena gravitasi. */
    fun movedCount(board: List<Int>, size: Int): Int {
        val after = apply(board, size)
        return board.indices.count { board[it] != after[it] }
    }
}
