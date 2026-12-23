package id.rosdie.puzzle.domain.model

/** Panduan paritas: papan geser hanya bisa selesai bila paritasnya benar. */
object TileParityGuide {

    /** Jumlah pasangan ubin yang urutannya terbalik. Ubin 0 adalah kosong. */
    fun inversions(board: List<Int>): Int {
        val tiles = board.filter { it > 0 }
        var count = 0
        for (i in tiles.indices) {
            for (j in i + 1 until tiles.size) {
                if (tiles[i] > tiles[j]) count++
            }
        }
        return count
    }

    /** Baris kotak kosong dihitung dari bawah, mulai 1. */
    fun blankRowFromBottom(board: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        val index = board.indexOf(0)
        if (index < 0) return 0
        return size - index / size
    }

    /** Benar bila papan bisa diselesaikan. */
    fun isSolvable(board: List<Int>, size: Int): Boolean {
        if (size <= 0 || board.size != size * size) return false
        val inv = inversions(board)
        return if (size % 2 == 1) {
            inv % 2 == 0
        } else {
            (inv + blankRowFromBottom(board, size)) % 2 == 1
        }
    }
}
