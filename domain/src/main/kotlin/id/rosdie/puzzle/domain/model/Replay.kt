package id.rosdie.puzzle.domain.model

/**
 * Logika putar ulang permainan: riwayat papan diputar bingkai demi bingkai.
 * Indeks bingkai selalu dijepit ke rentang riwayat yang valid.
 */
object Replay {

    /** Indeks valid untuk riwayat berisi [frameCount] bingkai. */
    fun clampIndex(index: Int, frameCount: Int): Int =
        if (frameCount <= 0) -1 else index.coerceIn(0, frameCount - 1)

    /** Indeks setelah melangkah [delta] bingkai dari [index]. */
    fun step(index: Int, delta: Int, frameCount: Int): Int =
        clampIndex(index + delta, frameCount)

    /** Kemajuan putar ulang 0..1 untuk posisi slider. */
    fun progress(index: Int, frameCount: Int): Float =
        if (frameCount <= 1) 1f else clampIndex(index, frameCount).toFloat() / (frameCount - 1)

    /** Indeks bingkai untuk posisi slider [value] 0..1. */
    fun indexForProgress(value: Float, frameCount: Int): Int {
        if (frameCount <= 0) return -1
        val clamped = value.coerceIn(0f, 1f)
        return kotlin.math.round(clamped * (frameCount - 1)).toInt()
    }

    fun isAtEnd(index: Int, frameCount: Int): Boolean = frameCount > 0 && index >= frameCount - 1

    fun isAtStart(index: Int): Boolean = index <= 0
}
