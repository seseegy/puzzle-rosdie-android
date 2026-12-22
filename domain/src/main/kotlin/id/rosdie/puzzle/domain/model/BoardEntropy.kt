package id.rosdie.puzzle.domain.model

/** Entropi papan: ukur kekacauan dari jarak Manhattan semua ubin. */
object BoardEntropy {

    /** Total jarak Manhattan ubin ke posisi rumah. Ubin 0 adalah kosong. */
    fun totalDistance(board: List<Int>, size: Int): Int {
        if (size <= 0 || board.size != size * size) return 0
        var sum = 0
        for ((index, tile) in board.withIndex()) {
            if (tile <= 0) continue
            val home = tile - 1
            sum += kotlin.math.abs(index / size - home / size) +
                kotlin.math.abs(index % size - home % size)
        }
        return sum
    }

    /** Entropi 0..100 terhadap jarak maksimum kasar papan. */
    fun percent(board: List<Int>, size: Int): Int {
        if (size <= 1) return 0
        val maxDist = size * size * (size - 1)
        if (maxDist == 0) return 0
        return (totalDistance(board, size) * 100 / maxDist).coerceIn(0, 100)
    }

    /** Label kekacauan untuk tampilan. */
    fun label(board: List<Int>, size: Int): String = when {
        totalDistance(board, size) == 0 -> "solved"
        percent(board, size) < 15 -> "calm"
        percent(board, size) < 35 -> "mixed"
        else -> "wild"
    }
}
