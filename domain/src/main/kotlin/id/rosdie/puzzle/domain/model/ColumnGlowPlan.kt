package id.rosdie.puzzle.domain.model

/** Cahaya kolom: terang kolom utuh tiap bingkai. */
object ColumnGlowPlan {
    fun alphaPercent(frame: Int, wholeColumns: Int): Int =
        if (wholeColumns <= 0) 0 else (100 - frame.coerceAtLeast(0) * 20).coerceIn(0, 100)
    fun bonus(wholeColumns: Int): Int = wholeColumns.coerceAtLeast(0) * 30
}
