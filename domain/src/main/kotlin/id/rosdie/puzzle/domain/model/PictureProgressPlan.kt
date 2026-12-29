package id.rosdie.puzzle.domain.model

/** Kemajuan gambar: ubin gambar yang sudah di rumah. */
object PictureProgressPlan {
    fun percent(homeTiles: Int, totalTiles: Int): Int {
        if (totalTiles <= 0) return 0
        return homeTiles.coerceIn(0, totalTiles) * 100 / totalTiles
    }
    fun label(homeTiles: Int, totalTiles: Int): String = when {
        percent(homeTiles, totalTiles) >= 100 -> "WHOLE"
        percent(homeTiles, totalTiles) >= 50 -> "HALF"; else -> "START"
    }
}
