package id.rosdie.puzzle.domain.model

/** Transformasi papan untuk latihan: cermin dan putar papan persegi. */
object BoardMirror {

    /** Cermin horizontal: balik tiap baris. */
    fun mirrorHorizontal(board: List<Int>, size: Int): List<Int> {
        if (size <= 0 || board.size != size * size) return board
        val out = MutableList(board.size) { 0 }
        for (r in 0 until size) for (c in 0 until size) {
            out[r * size + (size - 1 - c)] = board[r * size + c]
        }
        return out
    }

    /** Putar 90 derajat searah jarum jam. */
    fun rotate90(board: List<Int>, size: Int): List<Int> {
        if (size <= 0 || board.size != size * size) return board
        val out = MutableList(board.size) { 0 }
        for (r in 0 until size) for (c in 0 until size) {
            out[c * size + (size - 1 - r)] = board[r * size + c]
        }
        return out
    }

    /** Putar [times] kali 90 derajat. */
    fun rotate(board: List<Int>, size: Int, times: Int): List<Int> {
        var b = board
        repeat(((times % 4) + 4) % 4) { b = rotate90(b, size) }
        return b
    }
}
