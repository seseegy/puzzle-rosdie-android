package id.rosdie.puzzle.domain.model

/** Efisiensi gerakan: bandingkan gerakan pemain dengan jumlah optimal solver. */
object MoveEfficiency {

    enum class Grade { PERFECT, GREAT, GOOD, FAIR, LONG }

    /** Rasio efisiensi 0..1; 1 berarti sama dengan optimal. */
    fun ratio(moves: Int, optimal: Int): Float {
        if (moves <= 0 || optimal <= 0) return 0f
        return (optimal.toFloat() / moves).coerceIn(0f, 1f)
    }

    /** Nilai efisiensi dari rasio. */
    fun grade(moves: Int, optimal: Int): Grade {
        val r = ratio(moves, optimal)
        return when {
            moves <= 0 || optimal <= 0 -> Grade.LONG
            r >= 0.99f -> Grade.PERFECT
            r >= 0.75f -> Grade.GREAT
            r >= 0.55f -> Grade.GOOD
            r >= 0.35f -> Grade.FAIR
            else -> Grade.LONG
        }
    }

    /** Gerakan berlebih di atas optimal. */
    fun extraMoves(moves: Int, optimal: Int): Int = maxOf(0, moves - optimal)
}
