package id.rosdie.puzzle.domain.model

/** Zona ketepatan: persen gerak baik. */
object AccuracyZonePlan {
    fun percent(goodMoves: Int, totalMoves: Int): Int =
        if (totalMoves <= 0) 0 else (goodMoves.coerceAtLeast(0) * 100 / totalMoves).coerceAtMost(100)
    fun zone(goodMoves: Int, totalMoves: Int): String = when {
        percent(goodMoves, totalMoves) >= 90 -> "SHARP"; percent(goodMoves, totalMoves) >= 70 -> "GOOD"; else -> "ROUGH"
    }
}
