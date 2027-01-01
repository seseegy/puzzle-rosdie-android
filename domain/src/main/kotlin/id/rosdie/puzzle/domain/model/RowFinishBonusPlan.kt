package id.rosdie.puzzle.domain.model

/** Bonus baris selesai: bonus dari baris utuh. */
object RowFinishBonusPlan {
    fun bonus(wholeRows: Int, size: Int): Int = wholeRows.coerceIn(0, size.coerceAtLeast(0)) * 25
    fun allRows(wholeRows: Int, size: Int): Boolean = size > 0 && wholeRows >= size
}
