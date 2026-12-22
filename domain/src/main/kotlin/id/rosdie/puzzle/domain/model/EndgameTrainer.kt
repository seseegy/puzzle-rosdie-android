package id.rosdie.puzzle.domain.model

/** Latihan akhir: fokus dua baris terakhir papan. */
object EndgameTrainer {

    /** Ubin dua baris terakhir untuk papan [size]. */
    fun endgameTiles(size: Int): List<Int> {
        if (size < 2) return emptyList()
        val start = (size - 2) * size + 1
        return (start until size * size).toList()
    }

    /** Benar bila semua baris di atas dua baris terakhir sudah benar. */
    fun isEndgame(board: List<Int>, size: Int): Boolean {
        if (size < 3 || board.size != size * size) return false
        val limit = (size - 2) * size
        for (i in 0 until limit) {
            if (board[i] != i + 1) return false
        }
        return true
    }

    /** Persen ubin akhir yang sudah di rumah, 0..100. */
    fun endgamePercent(board: List<Int>, size: Int): Int {
        if (size < 2 || board.size != size * size) return 0
        val tiles = endgameTiles(size)
        if (tiles.isEmpty()) return 100
        val done = tiles.count { board[it - 1] == it }
        return done * 100 / tiles.size
    }

    /** Tingkat latihan dari ukuran papan. */
    fun drillLevel(size: Int): String = when {
        size <= 3 -> "warm"
        size == 4 -> "classic"
        size == 5 -> "hard"
        else -> "expert"
    }
}
