package id.rosdie.puzzle.domain.model

/** Tonggak langkah: target langkah berikutnya. */
object MoveMilestonePlan {
    fun nextMilestone(moves: Int): Int = when {
        moves < 10 -> 10; moves < 25 -> 25; moves < 50 -> 50; moves < 100 -> 100; else -> moves + 50
    }
    fun remaining(moves: Int): Int = (nextMilestone(moves) - moves.coerceAtLeast(0)).coerceAtLeast(0)
    fun percent(moves: Int): Int {
        val target = nextMilestone(moves)
        return if (target == 0) 0 else moves.coerceAtLeast(0) * 100 / target
    }
}
