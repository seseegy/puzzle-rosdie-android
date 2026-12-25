package id.rosdie.puzzle.domain.model

/** Buru pola: deretan ubin berurutan pada satu baris. */
object PatternHunt {

    /** Deretan naik terpanjang pada daftar ubin. */
    fun longestRun(tiles: List<Int>): Int {
        if (tiles.isEmpty()) return 0
        var best = 1
        var run = 1
        for (i in 1 until tiles.size) {
            run = if (tiles[i] == tiles[i - 1] + 1) run + 1 else 1
            if (run > best) best = run
        }
        return best
    }

    /** Benar bila ada deretan minimal [length]. */
    fun hasRun(tiles: List<Int>, length: Int): Boolean =
        longestRun(tiles) >= length

    /** Poin pola dari deretan terpanjang. */
    fun points(tiles: List<Int>): Int =
        (longestRun(tiles) - 1).coerceAtLeast(0) * 20
}
