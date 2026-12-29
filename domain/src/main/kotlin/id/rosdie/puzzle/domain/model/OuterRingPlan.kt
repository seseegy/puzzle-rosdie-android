package id.rosdie.puzzle.domain.model

/** Cincin luar: semua sel tepi papan. */
object OuterRingPlan {
    fun indices(size: Int): List<Int> {
        if (size <= 0) return emptyList()
        val out = mutableSetOf<Int>()
        for (i in 0 until size) {
            out.add(i); out.add((size - 1) * size + i); out.add(i * size); out.add(i * size + size - 1)
        }
        return out.sorted()
    }
    fun homeCount(board: List<Int>, size: Int): Int =
        indices(size).count { it < board.size && (board[it] == it + 1 || board[it] == 0) }
    fun percent(board: List<Int>, size: Int): Int {
        val total = indices(size).size
        return if (total == 0) 0 else homeCount(board, size) * 100 / total
    }
}
