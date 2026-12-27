package id.rosdie.puzzle.domain.model

/** Efisiensi petunjuk: petunjuk lawan gerakan. */
object HintEfficiencyPlan {
    fun perHundred(hints: Int, moves: Int): Int =
        if (moves <= 0) 0 else hints.coerceAtLeast(0) * 100 / moves
    fun grade(hints: Int, moves: Int): String {
        if (moves <= 0) return "NONE"
        return when {
            hints <= 0 -> "MASTER"; perHundred(hints, moves) <= 5 -> "SHARP"
            perHundred(hints, moves) <= 15 -> "GOOD"; else -> "LEARNING"
        }
    }
    fun isEfficient(hints: Int, moves: Int): Boolean =
        grade(hints, moves) == "MASTER" || grade(hints, moves) == "SHARP"
}
