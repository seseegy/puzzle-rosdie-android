package id.rosdie.puzzle.domain.model

/** Ramalan selesai: perkiraan detik tersisa dari laju kemajuan. */
object SolveForecast {

    /** Perkiraan detik tersisa. Laju dalam ubin benar per menit. */
    fun secondsLeft(correct: Int, total: Int, perMinute: Double): Int {
        val left = (total - correct).coerceAtLeast(0)
        if (left == 0) return 0
        if (perMinute <= 0.0) return -1
        return (left / perMinute * 60).toInt()
    }

    /** Label ramalan. */
    fun label(correct: Int, total: Int, perMinute: Double): String {
        val seconds = secondsLeft(correct, total, perMinute)
        return when {
            seconds == 0 -> "DONE"
            seconds < 0 -> "UNKNOWN"
            seconds <= 60 -> "ALMOST"
            seconds <= 300 -> "SOON"
            else -> "LONG"
        }
    }

    /** Benar bila selesai dalam satu menit. */
    fun finishingSoon(correct: Int, total: Int, perMinute: Double): Boolean =
        secondsLeft(correct, total, perMinute) in 1..60
}
