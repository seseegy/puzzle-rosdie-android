package id.rosdie.puzzle.domain.model

/** Kuadran kosong: posisi kotak kosong. */
object BlankQuadrantPlan {
    fun quadrant(board: List<Int>, size: Int): String {
        val blank = board.indexOf(0)
        if (blank < 0 || size <= 0) return "NONE"
        val top = blank / size < size / 2
        val left = blank % size < size / 2
        return when { top && left -> "TL"; top -> "TR"; left -> "BL"; else -> "BR" }
    }
    fun isHomeQuadrant(board: List<Int>, size: Int): Boolean = quadrant(board, size) == "BR"
    fun isTop(board: List<Int>, size: Int): Boolean = quadrant(board, size).startsWith("T")
}
