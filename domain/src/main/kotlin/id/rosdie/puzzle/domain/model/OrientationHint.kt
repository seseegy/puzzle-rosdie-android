package id.rosdie.puzzle.domain.model

/** Saran orientasi: pilih tata letak dari rasio layar dan ukuran papan. */
object OrientationHint {

    enum class Layout { STACKED, SIDE_BY_SIDE, COMPACT }

    /** Tata letak dari lebar dan tinggi layar dalam dp. */
    fun layout(widthDp: Int, heightDp: Int, boardSize: Int): Layout {
        if (widthDp <= 0 || heightDp <= 0) return Layout.STACKED
        val landscape = widthDp > heightDp
        if (!landscape) return Layout.STACKED
        return if (boardSize >= 5 && widthDp < 700) Layout.COMPACT else Layout.SIDE_BY_SIDE
    }

    /** Ukuran papan maksimum dalam dp yang muat di layar. */
    fun maxBoardDp(widthDp: Int, heightDp: Int, paddingDp: Int = 32): Int {
        val limit = minOf(widthDp, heightDp) - paddingDp
        return limit.coerceAtLeast(0)
    }

    /** Ukuran satu ubin dalam dp. */
    fun tileDp(widthDp: Int, heightDp: Int, boardSize: Int, paddingDp: Int = 32): Int {
        if (boardSize <= 0) return 0
        return maxBoardDp(widthDp, heightDp, paddingDp) / boardSize
    }

    /** Benar bila ubin cukup besar untuk disentuh dengan nyaman. */
    fun touchFriendly(widthDp: Int, heightDp: Int, boardSize: Int): Boolean =
        tileDp(widthDp, heightDp, boardSize) >= 48
}
