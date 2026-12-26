package id.rosdie.puzzle.domain.model

/** Bonus ubin pulang: ubin jauh yang kembali. */
object TileReturnBonus {
    fun bonus(distanceBefore: Int): Int = when {
        distanceBefore >= 6 -> 120; distanceBefore >= 4 -> 80; distanceBefore >= 2 -> 40; distanceBefore == 1 -> 10; else -> 0
    }
    fun isLongReturn(distanceBefore: Int): Boolean = distanceBefore >= 4
    fun label(distanceBefore: Int): String = if (isLongReturn(distanceBefore)) "LONG" else "SHORT"
}
