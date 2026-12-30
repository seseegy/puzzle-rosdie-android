package id.rosdie.puzzle.domain.model

/** Bingkai papan: tebal garis tepi dari tingkat tema. */
object BoardBorderPlan {
    fun borderDp(level: Int): Int = when (level.coerceIn(0, 3)) {
        0 -> 0; 1 -> 2; 2 -> 4; else -> 8
    }
    fun hasBorder(level: Int): Boolean = borderDp(level) > 0
    fun label(level: Int): String = if (hasBorder(level)) "FRAMED" else "PLAIN"
}
