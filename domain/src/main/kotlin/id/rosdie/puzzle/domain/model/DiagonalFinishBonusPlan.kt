package id.rosdie.puzzle.domain.model

/** Bonus diagonal selesai: ubin diagonal yang rumah. */
object DiagonalFinishBonusPlan {
    fun homeCount(tiles: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        var count = 0
        for (i in 0 until size) {
            val idx = i * size + i
            if (idx < tiles.size && tiles[idx] == idx + 1) count++
        }
        return count
    }
    fun bonus(tiles: List<Int>, size: Int): Int = homeCount(tiles, size) * 15
}
