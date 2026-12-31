package id.rosdie.puzzle.domain.model

/** Cahaya sudut: terang dari sudut yang sudah rumah. */
object CornerGlowPlan {
    fun glowPercent(cornersHome: Int): Int = cornersHome.coerceIn(0, 4) * 25
    fun isFull(cornersHome: Int): Boolean = cornersHome >= 4
    fun label(cornersHome: Int): String = when {
        isFull(cornersHome) -> "FULL"; cornersHome >= 1 -> "LIT"; else -> "DARK"
    }
}
