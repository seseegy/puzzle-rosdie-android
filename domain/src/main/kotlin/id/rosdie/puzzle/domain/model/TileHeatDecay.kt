package id.rosdie.puzzle.domain.model

/** Panas ubin: nilai panas turun tiap gerakan berlalu. */
object TileHeatDecay {

    /** Panas setelah [movesAgo] gerakan. Turun 20 per gerakan. */
    fun heat(movesAgo: Int): Int =
        (100 - movesAgo.coerceAtLeast(0) * 20).coerceAtLeast(0)

    /** Benar bila ubin masih panas, di atas 40. */
    fun isHot(movesAgo: Int): Boolean = heat(movesAgo) > 40

    /** Label panas untuk warna ubin. */
    fun label(movesAgo: Int): String = when {
        heat(movesAgo) >= 80 -> "HOT"
        heat(movesAgo) >= 40 -> "WARM"
        heat(movesAgo) > 0 -> "COOL"
        else -> "COLD"
    }

    /** Gerakan sampai ubin dingin penuh. */
    fun movesToCold(): Int = 5
}
