package id.rosdie.puzzle.domain.model

/** Pilihan gerak kosong: jumlah arah dari posisi kosong. */
object BlankMoveOptionsPlan {
    fun options(blankIndex: Int, size: Int): Int {
        if (size <= 0 || blankIndex !in 0 until size * size) return 0
        val row = blankIndex / size; val col = blankIndex % size
        var count = 0
        if (row > 0) count++; if (row < size - 1) count++
        if (col > 0) count++; if (col < size - 1) count++
        return count
    }
    fun isCorner(blankIndex: Int, size: Int): Boolean = options(blankIndex, size) == 2
}
