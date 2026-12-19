package id.rosdie.puzzle.domain.model

/**
 * Prakiraan bintang langsung selama bermain.
 *
 * Sisa langkah diperkirakan dari jarak Manhattan papan: batas bawah jumlah langkah
 * yang masih dibutuhkan (setiap langkah mengubah jarak Manhattan paling banyak 1).
 * Prakiraan memakai langkah sejauh ini ditambah batas bawah itu, jadi hasilnya adalah
 * bintang terbaik yang masih bisa dicapai bila sisa permainan dimainkan sempurna.
 */
object StarForecast {

    /** Jumlah jarak Manhattan semua tile bernomor ke posisi rumahnya. */
    fun manhattanDistance(size: Int, tiles: List<Int>): Int {
        require(size >= 2) { "Ukuran grid tidak valid: $size" }
        require(tiles.size == size * size) { "Jumlah tile ${tiles.size} tidak sama dengan ${size * size}" }
        var sum = 0
        for ((index, tile) in tiles.withIndex()) {
            if (tile == 0) continue
            val home = tile - 1
            sum += kotlin.math.abs(index / size - home / size) + kotlin.math.abs(index % size - home % size)
        }
        return sum
    }

    /** Perkiraan sisa langkah minimum dari posisi papan saat ini. */
    fun estimatedRemainingMoves(size: Int, tiles: List<Int>): Int = manhattanDistance(size, tiles)

    /** Bintang bila permainan selesai dalam [moves] langkah total. */
    fun starsForTotalMoves(moves: Int, threeStarMax: Int, twoStarMax: Int): Int = when {
        moves <= threeStarMax -> 3
        moves <= twoStarMax -> 2
        else -> 1
    }

    /** Bintang terbaik yang masih bisa dicapai: langkah sejauh ini + sisa minimum. */
    fun forecastStars(moves: Int, estimatedRemaining: Int, threeStarMax: Int, twoStarMax: Int): Int =
        starsForTotalMoves(moves + estimatedRemaining, threeStarMax, twoStarMax)

    /**
     * Sisa kelonggaran langkah untuk tetap meraih 3 bintang.
     * Positif: masih ada kelonggaran. Negatif: 3 bintang sudah tidak terjangkau
     * walaupun sisa permainan sempurna.
     */
    fun movesLeftForThreeStars(moves: Int, estimatedRemaining: Int, threeStarMax: Int): Int =
        threeStarMax - (moves + estimatedRemaining)
}
