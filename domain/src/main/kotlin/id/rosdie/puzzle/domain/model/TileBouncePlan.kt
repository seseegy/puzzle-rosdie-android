package id.rosdie.puzzle.domain.model

/** Pantulan ubin: tinggi pantul turun tiap bingkai. */
object TileBouncePlan {
    fun offsetDp(frame: Int): Int = when (frame.coerceIn(0, 4)) { 0 -> 0; 1 -> 6; 2 -> 3; 3 -> 1; else -> 0 }
    fun isDone(frame: Int): Boolean = frame >= 4
}
