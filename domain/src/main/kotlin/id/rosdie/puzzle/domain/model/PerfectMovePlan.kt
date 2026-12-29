package id.rosdie.puzzle.domain.model

/** Langkah sempurna: ubin tiba di rumah dan tetap di sana. */
object PerfectMovePlan {
    fun points(perfectMoves: Int, totalMoves: Int): Int {
        if (totalMoves <= 0) return 0
        return perfectMoves.coerceIn(0, totalMoves) * 100 / totalMoves
    }
    fun label(perfectMoves: Int, totalMoves: Int): String = when {
        totalMoves <= 0 -> "NONE"; points(perfectMoves, totalMoves) >= 80 -> "PERFECT"
        points(perfectMoves, totalMoves) >= 50 -> "GOOD"; else -> "LOW"
    }
}
