package id.rosdie.puzzle.domain.model

/** Tantangan sudut: empat ubin sudut harus pulang sebelum ubin lain dinilai. */
object CornerChallenge {

    /** Indeks sudut untuk papan [size]. */
    fun cornerIndexes(size: Int): List<Int> {
        if (size < 2) return emptyList()
        return listOf(0, size - 1, size * (size - 1), size * size - 1)
    }

    /** Ubin yang rumahnya di sudut. */
    fun cornerTiles(size: Int): List<Int> = cornerIndexes(size).map { it + 1 }.filter { it < size * size }

    /** Jumlah sudut yang sudah pulang. */
    fun placedCorners(board: List<Int>, size: Int): Int =
        cornerIndexes(size).count { i -> board.getOrNull(i) == i + 1 }

    /** Skor: 250 per sudut, bonus 500 bila semua sudut pulang. */
    fun score(board: List<Int>, size: Int): Int {
        val placed = placedCorners(board, size)
        val total = cornerIndexes(size).size
        return placed * 250 + if (total > 0 && placed == total) 500 else 0
    }
}
