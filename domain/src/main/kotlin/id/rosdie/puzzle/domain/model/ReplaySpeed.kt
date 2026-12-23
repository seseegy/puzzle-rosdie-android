package id.rosdie.puzzle.domain.model

/** Kecepatan putar ulang: jeda antar langkah menurut persen kecepatan. */
object ReplaySpeed {

    const val BASE_DELAY_MS = 600

    /** Jeda satu langkah dalam milidetik pada kecepatan [percent]. */
    fun frameDelayMs(percent: Int): Int {
        val safe = percent.coerceIn(25, 800)
        return BASE_DELAY_MS * 100 / safe
    }

    /** Total lama putar ulang untuk [moves] langkah. */
    fun totalDurationMs(moves: Int, percent: Int): Int =
        moves.coerceAtLeast(0) * frameDelayMs(percent)

    /** Label kecepatan tampil. */
    fun label(percent: Int): String = when (percent) {
        50 -> "0.5x"
        100 -> "1x"
        200 -> "2x"
        400 -> "4x"
        else -> percent.toString() + "%"
    }

    /** Kecepatan berikutnya dalam daftar pilihan, berputar ke awal. */
    fun nextSpeed(percent: Int): Int = when (percent) {
        50 -> 100
        100 -> 200
        200 -> 400
        else -> 50
    }
}
