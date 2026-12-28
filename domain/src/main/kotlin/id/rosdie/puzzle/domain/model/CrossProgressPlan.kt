package id.rosdie.puzzle.domain.model

/** Kemajuan silang: baris tengah plus kolom tengah. */
object CrossProgressPlan {
    fun crossIndices(size: Int): List<Int> {
        if (size <= 0) return emptyList()
        val mid = size / 2
        val out = mutableSetOf<Int>()
        for (i in 0 until size) { out.add(mid * size + i); out.add(i * size + mid) }
        return out.sorted()
    }
    fun homeCount(board: List<Int>, size: Int): Int =
        crossIndices(size).count { it < board.size && (board[it] == it + 1 || board[it] == 0) }
    fun percent(board: List<Int>, size: Int): Int {
        val total = crossIndices(size).size
        return if (total == 0) 0 else homeCount(board, size) * 100 / total
    }
}
