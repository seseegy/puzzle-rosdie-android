package id.rosdie.puzzle.domain.model

/** Cahaya baris: terang baris utuh tiap bingkai. */
object RowGlowPlan {
    fun alphaPercent(frame: Int, wholeRows: Int): Int =
        if (wholeRows <= 0) 0 else (100 - frame.coerceAtLeast(0) * 20).coerceIn(0, 100)
    fun isVisible(frame: Int, wholeRows: Int): Boolean = alphaPercent(frame, wholeRows) > 0
}
