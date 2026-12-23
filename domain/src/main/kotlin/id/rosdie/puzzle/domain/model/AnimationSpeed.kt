package id.rosdie.puzzle.domain.model

/** Kecepatan animasi: lama geser ubin menurut ukuran papan dan tingkat. */
object AnimationSpeed {

    /** Lama geser dalam milidetik. Tingkat 0 lambat, 1 biasa, 2 cepat. */
    fun durationMs(boardSize: Int, speedLevel: Int): Int {
        val base = 220 - (boardSize.coerceIn(2, 6) - 3) * 20
        val scaled = when (speedLevel.coerceIn(0, 2)) {
            0 -> base * 3 / 2
            2 -> base / 2
            else -> base
        }
        return scaled.coerceIn(80, 400)
    }

    /** Benar bila animasi terasa halus, tidak terlalu lama. */
    fun isSmooth(boardSize: Int, speedLevel: Int): Boolean =
        durationMs(boardSize, speedLevel) <= 250

    /** Label tingkat kecepatan. */
    fun label(speedLevel: Int): String = when (speedLevel.coerceIn(0, 2)) {
        0 -> "slow"
        2 -> "fast"
        else -> "normal"
    }
}
