package id.rosdie.puzzle.domain.model

/** Jalur kotak kosong: jarak dan arah ke ubin target. */
object BlankPath {

    /** Jarak Manhattan kotak kosong ke ubin [targetTile], -1 bila tidak ada. */
    fun distance(board: List<Int>, size: Int, targetTile: Int): Int {
        if (size <= 0) return -1
        val blank = board.indexOf(0)
        val target = board.indexOf(targetTile)
        if (blank < 0 || target < 0) return -1
        val rowDiff = blank / size - target / size
        val colDiff = blank % size - target % size
        val absRow = if (rowDiff < 0) -rowDiff else rowDiff
        val absCol = if (colDiff < 0) -colDiff else colDiff
        return absRow + absCol
    }

    /** Arah pertama kotak kosong menuju ubin target. */
    fun directionHint(board: List<Int>, size: Int, targetTile: Int): String {
        if (size <= 0) return "none"
        val blank = board.indexOf(0)
        val target = board.indexOf(targetTile)
        if (blank < 0 || target < 0 || blank == target) return "none"
        val blankRow = blank / size
        val targetRow = target / size
        if (targetRow < blankRow) return "up"
        if (targetRow > blankRow) return "down"
        return if (target % size < blank % size) "left" else "right"
    }

    /** Benar bila kotak kosong sudah menempel ubin target. */
    fun isNextTo(board: List<Int>, size: Int, targetTile: Int): Boolean =
        distance(board, size, targetTile) == 1
}
