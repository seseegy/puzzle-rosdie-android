package id.rosdie.puzzle.domain.model

/** Gerakan akhir: satu ubin dari selesai. */
object FinalMovePlan {
    fun wrongTiles(board: List<Int>): Int = board.indices.count { board[it] != 0 && board[it] != it + 1 }
    fun isOneMoveAway(board: List<Int>, size: Int): Boolean {
        if (size <= 0 || board.size != size * size) return false
        val blank = board.indexOf(0); if (blank < 0) return false
        val neighbors = listOf(blank - 1, blank + 1, blank - size, blank + size)
        return neighbors.any { n ->
            n in board.indices && kotlin.math.abs(n % size - blank % size) + kotlin.math.abs(n / size - blank / size) == 1 &&
            board.toMutableList().also { it[blank] = it[n]; it[n] = 0 }
                .withIndex().all { (i, v) -> v == 0 || v == i + 1 }
        }
    }
    fun label(board: List<Int>, size: Int): String = if (isOneMoveAway(board, size)) "ONE_LEFT" else "PLAYING"
}
