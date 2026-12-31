package id.rosdie.puzzle.domain.model

/** Cahaya tepi: terang dari ubin tepi yang rumah. */
object EdgeGlowPlan {
    fun glowPercent(edgeHome: Int, edgeTotal: Int): Int =
        if (edgeTotal <= 0) 0 else (edgeHome.coerceAtLeast(0) * 100 / edgeTotal).coerceAtMost(100)
    fun isFull(edgeHome: Int, edgeTotal: Int): Boolean = edgeTotal > 0 && edgeHome >= edgeTotal
}
