package id.rosdie.puzzle.domain.model

/** Geser baris: posisi baru melingkar dalam baris sama. */
object RowShiftPlan {
    fun targetIndex(index: Int, size: Int, shift: Int): Int {
        if (size <= 0 || index < 0) return index
        val row = index / size; val col = index % size
        val newCol = ((col + shift) % size + size) % size
        return row * size + newCol
    }
    fun isWrap(index: Int, size: Int, shift: Int): Boolean =
        size > 0 && (index % size + shift >= size || index % size + shift < 0)
}
