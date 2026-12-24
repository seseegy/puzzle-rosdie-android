package id.rosdie.puzzle.domain.model

/** Kemajuan kolom: berapa ubin sudah di rumah pada tiap kolom. */
object ColumnProgress {

    /** Jumlah ubin benar pada kolom [col]. Ubin rumah sel i adalah i+1. */
    fun correctInColumn(board: List<Int>, size: Int, col: Int): Int {
        if (size <= 0 || col < 0 || col >= size) return 0
        var count = 0
        for (row in 0 until size) {
            val index = row * size + col
            if (index < board.size && board[index] == index + 1) count++
        }
        return count
    }

    /** Kemajuan semua kolom. */
    fun allColumns(board: List<Int>, size: Int): List<Int> =
        (0 until size.coerceAtLeast(0)).map { correctInColumn(board, size, it) }

    /** Kolom paling maju, atau -1 bila papan kosong. */
    fun bestColumn(board: List<Int>, size: Int): Int {
        val cols = allColumns(board, size)
        if (cols.isEmpty()) return -1
        return cols.indices.maxByOrNull { cols[it] } ?: -1
    }
}
