package id.rosdie.puzzle.domain.model

/** Efisiensi urung: urung lawan gerakan. */
object UndoEfficiencyPlan {
    fun perHundred(undos: Int, moves: Int): Int =
        if (moves <= 0) 0 else undos.coerceAtLeast(0) * 100 / moves
    fun grade(undos: Int, moves: Int): String {
        if (moves <= 0) return "NONE"
        return when {
            undos <= 0 -> "PRECISE"; perHundred(undos, moves) <= 5 -> "STEADY"
            perHundred(undos, moves) <= 15 -> "CAREFUL"; else -> "REVISING"
        }
    }
    fun isSteady(undos: Int, moves: Int): Boolean =
        grade(undos, moves) == "PRECISE" || grade(undos, moves) == "STEADY"
}
