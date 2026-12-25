package id.rosdie.puzzle.domain.model

/** Bonus sudut: kotak kosong di sudut akhir memberi poin ekstra. */
object BlankCornerBonus {

    /** Benar bila indeks adalah sudut papan [size]. */
    fun isCorner(index: Int, size: Int): Boolean {
        if (size <= 0) return false
        val last = size * size - 1
        return index == 0 || index == size - 1 || index == last - size + 1 || index == last
    }

    /** Bonus poin dari posisi kotak kosong. */
    fun bonus(board: List<Int>, size: Int): Int {
        val blank = board.indexOf(0)
        if (blank < 0) return 0
        return when {
            blank == size * size - 1 -> 100
            isCorner(blank, size) -> 40
            else -> 0
        }
    }

    /** Benar bila kosong tepat di rumah akhirnya. */
    fun isHome(board: List<Int>, size: Int): Boolean =
        board.indexOf(0) == size * size - 1
}
