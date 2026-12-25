package id.rosdie.puzzle.domain.model

/** Hemat gerakan: rasio gerakan pemain lawan gerakan ideal solver. */
object MoveEconomy {

    /** Persen hemat. 100 berarti sama dengan ideal. */
    fun economyPercent(moves: Int, optimal: Int): Int {
        if (moves <= 0 || optimal <= 0) return 0
        return (optimal * 100 / moves).coerceAtMost(100)
    }

    /** Gerakan ekstra di atas ideal. */
    fun extraMoves(moves: Int, optimal: Int): Int =
        (moves - optimal).coerceAtLeast(0)

    /** Nilai hemat. */
    fun grade(moves: Int, optimal: Int): String = when {
        economyPercent(moves, optimal) >= 90 -> "S"
        economyPercent(moves, optimal) >= 70 -> "A"
        economyPercent(moves, optimal) >= 50 -> "B"
        economyPercent(moves, optimal) >= 30 -> "C"
        else -> "D"
    }
}
