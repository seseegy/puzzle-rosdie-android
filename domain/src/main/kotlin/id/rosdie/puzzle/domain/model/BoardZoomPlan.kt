package id.rosdie.puzzle.domain.model

/** Perbesar papan: tingkat zoom ubah ukuran ubin. */
object BoardZoomPlan {
    fun zoomPercent(level: Int): Int = when (level.coerceIn(0, 3)) {
        0 -> 100; 1 -> 110; 2 -> 125; else -> 150
    }
    fun tileSizeDp(baseDp: Int, level: Int): Int = baseDp.coerceAtLeast(0) * zoomPercent(level) / 100
    fun label(level: Int): String = if (level <= 0) "NORMAL" else "ZOOM"
}
