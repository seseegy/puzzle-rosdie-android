package id.rosdie.puzzle.domain.model

/** Sudut ubin: radius sudut dari ukuran ubin. */
object TileCornerPlan {
    fun cornerDp(tileDp: Int, level: Int): Int {
        val percent = when (level.coerceIn(0, 3)) { 0 -> 0; 1 -> 10; 2 -> 20; else -> 35 }
        return tileDp.coerceAtLeast(0) * percent / 100
    }
    fun isRound(level: Int): Boolean = level >= 2
}
