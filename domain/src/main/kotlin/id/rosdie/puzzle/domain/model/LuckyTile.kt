package id.rosdie.puzzle.domain.model

/** Ubin beruntung: satu ubin pilihan benih harian. */
object LuckyTile {

    /** Nomor ubin beruntung, 1 sampai total ubin. */
    fun luckyTile(seed: Int, totalTiles: Int): Int {
        if (totalTiles <= 0) return -1
        val safe = kotlin.math.abs(seed)
        return safe % totalTiles + 1
    }

    /** Bonus bila ubin beruntung pulang pertama. */
    fun bonus(tile: Int, seed: Int, totalTiles: Int): Int =
        if (tile == luckyTile(seed, totalTiles)) 75 else 0

    /** Benar bila ubin ini ubin beruntung. */
    fun isLucky(tile: Int, seed: Int, totalTiles: Int): Boolean =
        tile == luckyTile(seed, totalTiles)
}
