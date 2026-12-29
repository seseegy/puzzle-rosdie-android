package id.rosdie.puzzle.domain.model

/** Pola segitiga: baris atas menyempit ke bawah. */
object TrianglePatternPlan {
    fun indices(size: Int): List<Int> {
        if (size <= 0) return emptyList()
        val out = mutableListOf<Int>()
        for (row in 0 until size) for (col in row until size - row) out.add(row * size + col)
        return out
    }
    fun homeCount(board: List<Int>, size: Int): Int =
        indices(size).count { it < board.size && (board[it] == it + 1 || board[it] == 0) }
}
