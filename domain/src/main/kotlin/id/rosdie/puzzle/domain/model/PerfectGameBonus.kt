package id.rosdie.puzzle.domain.model

/** Bonus sempurna: tanpa undo, tanpa petunjuk, langkah dekat optimal. */
object PerfectGameBonus {

    /** Benar bila permainan sempurna. */
    fun isPerfect(undos: Int, hints: Int, moves: Int, optimal: Int): Boolean =
        undos == 0 && hints == 0 && moves <= optimal * 3 / 2

    /** Bonus poin untuk permainan ini. */
    fun bonus(undos: Int, hints: Int, moves: Int, optimal: Int, size: Int): Int =
        if (isPerfect(undos, hints, moves, optimal)) size * size * 10 else 0

    /** Alasan bonus gagal, atau PERFECT. */
    fun reason(undos: Int, hints: Int, moves: Int, optimal: Int): String = when {
        undos > 0 -> "UNDO_USED"
        hints > 0 -> "HINT_USED"
        moves > optimal * 3 / 2 -> "TOO_MANY_MOVES"
        else -> "PERFECT"
    }
}
