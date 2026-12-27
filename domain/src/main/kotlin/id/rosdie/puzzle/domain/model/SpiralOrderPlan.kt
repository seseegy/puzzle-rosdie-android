package id.rosdie.puzzle.domain.model

/** Urutan spiral: sel papan dalam urutan spiral. */
object SpiralOrderPlan {
    fun positions(size: Int): List<Int> {
        if (size <= 0) return emptyList()
        val out = mutableListOf<Int>()
        var top = 0; var bottom = size - 1; var left = 0; var right = size - 1
        while (top <= bottom && left <= right) {
            for (col in left..right) out.add(top * size + col)
            top++
            for (row in top..bottom) out.add(row * size + right)
            right--
            if (top <= bottom) { for (col in right downTo left) out.add(bottom * size + col); bottom-- }
            if (left <= right) { for (row in bottom downTo top) out.add(row * size + left); left++ }
        }
        return out
    }
    fun homeCount(board: List<Int>, size: Int): Int =
        positions(size).count { it < board.size && board[it] == it + 1 }
    fun points(board: List<Int>, size: Int): Int = homeCount(board, size) * 10
}
