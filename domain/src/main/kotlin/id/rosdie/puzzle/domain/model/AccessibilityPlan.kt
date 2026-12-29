package id.rosdie.puzzle.domain.model

/** Rencana akses: ukuran sentuh minimum dan skala teks. */
object AccessibilityPlan {
    fun minTouchDp(largeText: Boolean): Int = if (largeText) 56 else 48
    fun textScalePercent(level: Int): Int = 100 + level.coerceIn(0, 3) * 15
    fun label(level: Int): String = when {
        level <= 0 -> "NORMAL"; level == 1 -> "LARGE"; else -> "EXTRA"
    }
}
