package id.rosdie.puzzle.domain.model

/** Jeda petunjuk: petunjuk berikutnya terbuka setelah beberapa langkah. */
object HintCooldown {

    const val COOLDOWN_MOVES = 5

    /** Langkah kurang sebelum petunjuk berikutnya boleh dipakai. */
    fun movesLeft(movesSinceHint: Int): Int =
        (COOLDOWN_MOVES - movesSinceHint).coerceAtLeast(0)

    /** Benar bila petunjuk boleh dipakai sekarang. */
    fun isReady(movesSinceHint: Int, hintsUsed: Int): Boolean =
        hintsUsed == 0 || movesLeft(movesSinceHint) == 0

    /** Persen jeda yang sudah lewat, 0 sampai 100. */
    fun percent(movesSinceHint: Int): Int =
        (movesSinceHint.coerceAtLeast(0) * 100 / COOLDOWN_MOVES).coerceAtMost(100)
}
