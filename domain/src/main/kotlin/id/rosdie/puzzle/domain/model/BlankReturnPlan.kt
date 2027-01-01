package id.rosdie.puzzle.domain.model

/** Sel kosong pulang: jarak kosong ke sudut rumah. */
object BlankReturnPlan {
    fun distance(blankIndex: Int, size: Int): Int {
        if (size <= 0 || blankIndex !in 0 until size * size) return 0
        return (size - 1 - blankIndex / size) + (size - 1 - blankIndex % size)
    }
    fun bonus(blankIndex: Int, size: Int): Int = if (distance(blankIndex, size) == 0) 40 else 0
}
