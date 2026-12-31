package id.rosdie.puzzle.domain.model

/** Kilau ubin: terang kilau turun tiap bingkai. */
object TileSparklePlan {
    fun alphaPercent(frame: Int): Int = (100 - frame.coerceAtLeast(0) * 25).coerceIn(0, 100)
    fun isVisible(frame: Int): Boolean = alphaPercent(frame) > 0
    fun frames(): Int = 4
}
