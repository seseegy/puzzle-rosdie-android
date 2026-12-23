package id.rosdie.puzzle.domain.model

/** Perkiraan tukar minimum: batas bawah langkah dari ubin salah tempat. */
object MinSwapsEstimate {

    /** Jumlah ubin yang belum pulang. Kotak kosong tidak dihitung. */
    fun misplaced(board: List<Int>): Int {
        var count = 0
        for ((index, tile) in board.withIndex()) {
            if (tile > 0 && tile != index + 1) count++
        }
        return count
    }

    /** Batas bawah tukar: tiap tukar memperbaiki paling banyak dua ubin. */
    fun lowerBound(board: List<Int>): Int = (misplaced(board) + 1) / 2

    /** Label jarak papan dari selesai. */
    fun label(board: List<Int>): String = when {
        misplaced(board) == 0 -> "solved"
        lowerBound(board) <= 2 -> "close"
        lowerBound(board) <= 6 -> "mid"
        else -> "far"
    }
}
