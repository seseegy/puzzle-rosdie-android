package id.rosdie.puzzle.domain.model

/** Deret tanpa urung: hadiah percaya diri. */
object UndoStreak {
    fun bonus(movesWithoutUndo: Int): Int = movesWithoutUndo.coerceAtLeast(0) * 4
    fun label(movesWithoutUndo: Int): String = when {
        movesWithoutUndo >= 40 -> "BOLD"; movesWithoutUndo >= 20 -> "SURE"; movesWithoutUndo >= 8 -> "CALM"; else -> "START"
    }
    fun isBold(movesWithoutUndo: Int): Boolean = movesWithoutUndo >= 40
}
