package id.rosdie.puzzle.domain.model

/** Detektor macet: ubin yang sama digerakkan berulang. */
object StuckDetector {
    fun repeats(moves: List<Int>, window: Int): Int {
        if (window <= 0) return 0
        val slice = moves.takeLast(window)
        return slice.size - slice.distinct().size
    }
    fun isStuck(moves: List<Int>): Boolean = moves.size >= 8 && repeats(moves, 8) >= 5
    fun advice(moves: List<Int>): String = if (isStuck(moves)) "TRY_HINT" else "KEEP_GOING"
}
