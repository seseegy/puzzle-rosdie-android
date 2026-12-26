package id.rosdie.puzzle.domain.model

/** Selisih kemenangan: skor lawan target. */
object VictoryMargin {
    fun margin(score: Int, target: Int): Int = score - target
    fun percent(score: Int, target: Int): Int = if (target <= 0) 0 else score * 100 / target
    fun label(score: Int, target: Int): String = when {
        percent(score, target) >= 150 -> "DOMINANT"; percent(score, target) >= 100 -> "WIN"; percent(score, target) >= 80 -> "CLOSE"; else -> "LOSS"
    }
    fun isWin(score: Int, target: Int): Boolean = target > 0 && score >= target
}
