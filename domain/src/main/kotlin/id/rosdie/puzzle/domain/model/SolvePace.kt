package id.rosdie.puzzle.domain.model

/** Tempo penyelesaian: gerakan per menit dan zona tempo. */
object SolvePace {

    enum class Zone { CALM, STEADY, FAST, BLAZING }

    /** Gerakan per menit. */
    fun movesPerMinute(moves: Int, elapsedMs: Long): Float {
        if (moves <= 0 || elapsedMs <= 0) return 0f
        return moves * 60_000f / elapsedMs
    }

    /** Zona tempo dari gerakan per menit. */
    fun zone(moves: Int, elapsedMs: Long): Zone {
        val p = movesPerMinute(moves, elapsedMs)
        return when {
            p < 20f -> Zone.CALM
            p < 45f -> Zone.STEADY
            p < 80f -> Zone.FAST
            else -> Zone.BLAZING
        }
    }

    /** Perkiraan sisa waktu (ms) untuk [remainingMoves] pada tempo sekarang. */
    fun etaMs(moves: Int, elapsedMs: Long, remainingMoves: Int): Long {
        val p = movesPerMinute(moves, elapsedMs)
        if (p <= 0f || remainingMoves <= 0) return 0L
        return (remainingMoves * 60_000f / p).toLong()
    }
}
