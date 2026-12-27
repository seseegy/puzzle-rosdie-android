package id.rosdie.puzzle.domain.model

/** Penanda putar ulang: momen penting permainan. */
object ReplayBookmarkPlan {
    fun nearest(moments: List<Int>, currentMove: Int): Int =
        moments.filter { it <= currentMove }.maxOrNull() ?: -1
    fun progressPercent(currentMove: Int, totalMoves: Int): Int =
        if (totalMoves <= 0) 0 else currentMove.coerceIn(0, totalMoves) * 100 / totalMoves
    fun hasBookmarkAt(moments: List<Int>, move: Int): Boolean = move in moments
    fun count(moments: List<Int>): Int = moments.distinct().size
}
