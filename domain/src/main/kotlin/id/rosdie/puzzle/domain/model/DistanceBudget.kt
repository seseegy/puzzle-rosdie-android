package id.rosdie.puzzle.domain.model

/** Anggaran jarak: sisa gerakan dari total jarak ubin. */
object DistanceBudget {
    fun totalDistance(board: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        var sum = 0
        for (i in board.indices) {
            val tile = board[i]; if (tile <= 0) continue
            val home = tile - 1
            sum += kotlin.math.abs(i / size - home / size) + kotlin.math.abs(i % size - home % size)
        }
        return sum
    }
    fun remaining(board: List<Int>, size: Int, budget: Int): Int = budget - totalDistance(board, size)
    fun isWithin(board: List<Int>, size: Int, budget: Int): Boolean = remaining(board, size, budget) >= 0
}
