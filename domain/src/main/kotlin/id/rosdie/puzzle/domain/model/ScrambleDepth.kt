package id.rosdie.puzzle.domain.model

/** Kedalaman acakan: nilai kesulitan papan dari jarak Manhattan total dan inversi. */
object ScrambleDepth {

    /** Total jarak Manhattan semua tile ke posisi rumah. */
    fun manhattanSum(board: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        var sum = 0
        for ((i, t) in board.withIndex()) {
            if (t == 0) continue
            val home = t - 1
            sum += kotlin.math.abs(i / size - home / size) + kotlin.math.abs(i % size - home % size)
        }
        return sum
    }

    /** Jumlah inversi tile bernomor. */
    fun inversions(board: List<Int>): Int {
        val tiles = board.filter { it != 0 }
        var inv = 0
        for (i in tiles.indices) for (j in i + 1 until tiles.size) {
            if (tiles[i] > tiles[j]) inv++
        }
        return inv
    }

    /** Skor kesulitan 0..100 dari jarak dan inversi. */
    fun difficultyScore(board: List<Int>, size: Int): Int {
        if (size <= 0 || board.isEmpty()) return 0
        val maxManhattan = size * size * (size - 1)
        val m = manhattanSum(board, size).toFloat() / maxOf(1, maxManhattan)
        val tiles = board.size - 1
        val maxInv = tiles * (tiles - 1) / 2
        val inv = inversions(board).toFloat() / maxOf(1, maxInv)
        return ((m * 0.6f + inv * 0.4f) * 100).toInt().coerceIn(0, 100)
    }
}
