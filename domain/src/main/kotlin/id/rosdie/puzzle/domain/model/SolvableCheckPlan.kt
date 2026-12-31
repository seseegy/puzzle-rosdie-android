package id.rosdie.puzzle.domain.model

/** Cek bisa selesai: paritas inversi tentukan bisa selesai. */
object SolvableCheckPlan {
    fun inversions(tiles: List<Int>): Int {
        var count = 0
        for (i in tiles.indices) for (j in i + 1 until tiles.size)
            if (tiles[i] != 0 && tiles[j] != 0 && tiles[i] > tiles[j]) count++
        return count
    }
    fun isSolvableOddSize(tiles: List<Int>): Boolean = inversions(tiles) % 2 == 0
}
