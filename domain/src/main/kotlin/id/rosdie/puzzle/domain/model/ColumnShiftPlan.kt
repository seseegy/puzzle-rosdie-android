package id.rosdie.puzzle.domain.model

/** Geser kolom: posisi baru melingkar dalam kolom sama. */
object ColumnShiftPlan {
    fun targetIndex(index: Int, size: Int, shift: Int): Int {
        if (size <= 0 || index < 0) return index
        val row = index / size; val col = index % size
        val newRow = ((row + shift) % size + size) % size
        return newRow * size + col
    }
    fun isWrap(index: Int, size: Int, shift: Int): Boolean =
        size > 0 && (index / size + shift >= size || index / size + shift < 0)
}
