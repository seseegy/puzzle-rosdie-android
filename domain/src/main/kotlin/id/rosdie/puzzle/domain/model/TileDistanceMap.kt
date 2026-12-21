package id.rosdie.puzzle.domain.model

/** Peta jarak tile: jarak Manhattan tiap sel ke posisi rumah tile-nya. */
object TileDistanceMap {

    /** Jarak per indeks sel; kotak kosong bernilai -1. */
    fun distances(board: List<Int>, size: Int): List<Int> {
        if (size <= 0) return emptyList()
        return board.mapIndexed { i, t ->
            if (t == 0) -1 else {
                val home = t - 1
                kotlin.math.abs(i / size - home / size) + kotlin.math.abs(i % size - home % size)
            }
        }
    }

    /** Tile terjauh dari rumah, atau null bila semua sudah benar. */
    fun farthestTile(board: List<Int>, size: Int): Int? {
        val d = distances(board, size)
        var best = -1
        var bestDist = 0
        for ((i, dist) in d.withIndex()) {
            if (dist > bestDist) { bestDist = dist; best = i }
        }
        return if (best < 0) null else board[best]
    }

    /** Jumlah tile yang berjarak tepat [distance] dari rumah. */
    fun countAtDistance(board: List<Int>, size: Int, distance: Int): Int =
        distances(board, size).count { it == distance }
}
