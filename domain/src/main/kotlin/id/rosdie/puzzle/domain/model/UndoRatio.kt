package id.rosdie.puzzle.domain.model

/** Rasio undo: persen langkah yang dibatalkan. */
object UndoRatio {

    /** Persen undo dari total langkah, 0 sampai 100. */
    fun percent(undos: Int, moves: Int): Int {
        if (moves <= 0) return 0
        return (undos.coerceAtLeast(0) * 100 / moves).coerceAtMost(100)
    }

    /** Nilai gaya main dari rasio undo. */
    fun style(undos: Int, moves: Int): String = when {
        percent(undos, moves) == 0 -> "BOLD"
        percent(undos, moves) <= 10 -> "CAREFUL"
        percent(undos, moves) <= 30 -> "THINKING"
        else -> "EXPLORING"
    }

    /** Benar bila pemain tidak pernah undo. */
    fun isBold(undos: Int): Boolean = undos == 0
}
