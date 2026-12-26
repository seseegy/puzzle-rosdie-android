package id.rosdie.puzzle.domain.model

/** Kelompok rumah: ubin benar dengan tetangga benar. */
object HomeCluster {
    fun clustered(board: List<Int>, size: Int): Int {
        if (size <= 0) return 0
        var count = 0
        for (i in board.indices) {
            if (board[i] != i + 1) continue
            val right = i % size < size - 1 && i + 1 < board.size && board[i + 1] == i + 2
            val down = i + size < board.size && board[i + size] == i + size + 1
            if (right || down) count++
        }
        return count
    }
    fun points(board: List<Int>, size: Int): Int = clustered(board, size) * 12
}
