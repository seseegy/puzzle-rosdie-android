package id.rosdie.puzzle.domain.model

/** Panduan pembuka: urutan ubin baris pertama dan target berikutnya. */
object OpeningGuide {

    /** Ubin baris pertama untuk papan [size]. */
    fun firstRowTiles(size: Int): List<Int> =
        if (size <= 0) emptyList() else (1..size).toList()

    /** Ubin pembuka berikutnya yang belum di rumah, null bila baris selesai. */
    fun nextTarget(board: List<Int>, size: Int): Int? {
        if (size <= 0 || board.size != size * size) return null
        for (tile in firstRowTiles(size)) {
            if (board[tile - 1] != tile) return tile
        }
        return null
    }

    /** Persen baris pertama yang sudah benar, 0..100. */
    fun firstRowPercent(board: List<Int>, size: Int): Int {
        if (size <= 0 || board.size != size * size) return 0
        val done = firstRowTiles(size).count { board[it - 1] == it }
        return done * 100 / size
    }

    /** Benar bila dua ubin terakhir baris pertama perlu trik putar. */
    fun needsRotationTrick(board: List<Int>, size: Int): Boolean {
        if (size < 3 || board.size != size * size) return false
        val secondLast = size - 1
        val last = size
        return board[secondLast - 1] == last && board[last - 1] == secondLast
    }
}
