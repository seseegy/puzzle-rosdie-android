package id.rosdie.puzzle.domain.model

/** Bonus papan sempurna: semua ubin rumah. */
object PerfectBoardBonusPlan {
    fun isPerfect(homeTiles: Int, totalTiles: Int): Boolean = totalTiles > 0 && homeTiles >= totalTiles
    fun bonus(homeTiles: Int, totalTiles: Int): Int = if (isPerfect(homeTiles, totalTiles)) 300 else 0
    fun missing(homeTiles: Int, totalTiles: Int): Int = (totalTiles - homeTiles).coerceAtLeast(0)
}
