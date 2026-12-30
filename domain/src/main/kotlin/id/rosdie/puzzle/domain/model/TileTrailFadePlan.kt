package id.rosdie.puzzle.domain.model

/** Jejak ubin memudar: terang jejak turun tiap langkah. */
object TileTrailFadePlan {
    fun alphaPercent(ageSteps: Int): Int = (100 - ageSteps.coerceAtLeast(0) * 20).coerceIn(0, 100)
    fun isVisible(ageSteps: Int): Boolean = alphaPercent(ageSteps) > 0
    fun maxAge(): Int = 4
}
