package id.rosdie.puzzle.domain.model

/** Cincin urutan papan: persen pasangan urut. */
object BoardOrderRingPlan {
    fun orderedPairs(tiles: List<Int>): Int {
        var count = 0
        for (i in 0 until tiles.size - 1) if (tiles[i] != 0 && tiles[i + 1] == tiles[i] + 1) count++
        return count
    }
    fun percent(tiles: List<Int>): Int =
        if (tiles.size < 2) 0 else orderedPairs(tiles) * 100 / (tiles.size - 1)
}
