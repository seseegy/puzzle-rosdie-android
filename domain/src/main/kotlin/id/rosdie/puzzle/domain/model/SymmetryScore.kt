package id.rosdie.puzzle.domain.model

/** Skor simetri: bandingkan papan dengan cermin kiri-kanan dan atas-bawah. */
object SymmetryScore {

    /** Pasangan cermin kiri-kanan yang sama nilainya terhadap rumah. */
    fun horizontalMatches(board: List<Int>, size: Int): Int {
        if (size <= 0 || board.size != size * size) return 0
        var matches = 0
        for (row in 0 until size) {
            for (col in 0 until size / 2) {
                val a = board[row * size + col]
                val b = board[row * size + (size - 1 - col)]
                if (isMirrorPair(a, b, size)) matches++
            }
        }
        return matches
    }

    private fun isMirrorPair(a: Int, b: Int, size: Int): Boolean {
        if (a == 0 || b == 0) return a == b
        val homeA = a - 1
        val homeB = b - 1
        return homeA / size == homeB / size &&
            homeA % size + homeB % size == size - 1
    }

    /** Persen simetri kiri-kanan, 0..100. */
    fun percent(board: List<Int>, size: Int): Int {
        if (size <= 1 || board.size != size * size) return 0
        val pairs = size * (size / 2)
        if (pairs == 0) return 100
        return horizontalMatches(board, size) * 100 / pairs
    }

    /** Label simetri untuk tampilan. */
    fun label(board: List<Int>, size: Int): String = when {
        percent(board, size) >= 80 -> "mirror"
        percent(board, size) >= 50 -> "balanced"
        else -> "wild"
    }
}
