package id.rosdie.puzzle.domain.model

/** Jendela gerakan: mutu gerakan terakhir. */
object MoveWindow {
    fun goodInWindow(goodMoves: List<Boolean>, window: Int): Int =
        if (window <= 0) 0 else goodMoves.takeLast(window).count { it }
    fun percent(goodMoves: List<Boolean>, window: Int): Int {
        val slice = if (window <= 0) emptyList() else goodMoves.takeLast(window)
        return if (slice.isEmpty()) 0 else slice.count { it } * 100 / slice.size
    }
    fun isHot(goodMoves: List<Boolean>, window: Int): Boolean = percent(goodMoves, window) >= 80
}
