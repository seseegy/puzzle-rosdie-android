package id.rosdie.puzzle.domain.model

/** Bonus tanpa urung: hadiah main bersih. */
object NoUndoBonus {
    fun bonus(undos: Int, moves: Int): Int = when {
        undos > 0 -> 0; moves <= 0 -> 0; moves <= 40 -> 150; moves <= 80 -> 100; else -> 50
    }
    fun label(undos: Int): String = if (undos <= 0) "CLEAN" else "USED"
    fun isClean(undos: Int): Boolean = undos <= 0
}
