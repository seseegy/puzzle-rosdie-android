package id.rosdie.puzzle.domain.model

/** Energi sesi: perkiraan energi dari menit bermain dan papan selesai. */
object SessionEnergy {

    /** Energi 0 sampai 100. Menit mengurangi, papan selesai menambah. */
    fun energy(minutes: Int, boardsSolved: Int): Int =
        (100 - minutes.coerceAtLeast(0) + boardsSolved.coerceAtLeast(0) * 5).coerceIn(0, 100)

    /** Label energi. */
    fun label(minutes: Int, boardsSolved: Int): String = when {
        energy(minutes, boardsSolved) >= 70 -> "FRESH"
        energy(minutes, boardsSolved) >= 40 -> "STEADY"
        energy(minutes, boardsSolved) >= 15 -> "TIRED"
        else -> "REST"
    }

    /** Benar bila istirahat disarankan. */
    fun shouldRest(minutes: Int, boardsSolved: Int): Boolean =
        energy(minutes, boardsSolved) < 15
}
