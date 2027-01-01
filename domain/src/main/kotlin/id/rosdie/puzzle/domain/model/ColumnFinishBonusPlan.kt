package id.rosdie.puzzle.domain.model

/** Bonus kolom selesai: bonus dari kolom utuh. */
object ColumnFinishBonusPlan {
    fun bonus(wholeColumns: Int, size: Int): Int = wholeColumns.coerceIn(0, size.coerceAtLeast(0)) * 25
    fun label(wholeColumns: Int, size: Int): String = when {
        size > 0 && wholeColumns >= size -> "FULL"; wholeColumns >= 1 -> "PART"; else -> "NONE"
    }
}
