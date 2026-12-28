package id.rosdie.puzzle.domain.model

/** Jarak kosong: langkah Manhattan ke sudut kanan bawah. */
object BlankManhattanPlan {
    fun distance(board: List<Int>, size: Int): Int {
        val blank = board.indexOf(0)
        if (blank < 0 || size <= 0) return -1
        val row = blank / size; val col = blank % size
        return (size - 1 - row) + (size - 1 - col)
    }
    fun isHome(board: List<Int>, size: Int): Boolean = distance(board, size) == 0
    fun label(board: List<Int>, size: Int): String = when (distance(board, size)) {
        -1 -> "NONE"; 0 -> "HOME"; 1 -> "NEAR"; else -> "FAR"
    }
}
