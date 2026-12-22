package id.rosdie.puzzle.domain.model

/** Pola target: susun ubin genap dan ganjil menjadi pola papan catur atau garis. */
object TargetPattern {

    enum class Pattern { CHECKER, STRIPES, BORDER, CROSS }

    /** Benar bila sel [index] harus berisi ubin genap pada pola. */
    fun wantsEven(pattern: Pattern, index: Int, size: Int): Boolean {
        if (size <= 0) return false
        val r = index / size
        val c = index % size
        return when (pattern) {
            Pattern.CHECKER -> (r + c) % 2 == 0
            Pattern.STRIPES -> r % 2 == 0
            Pattern.BORDER -> r == 0 || c == 0 || r == size - 1 || c == size - 1
            Pattern.CROSS -> r == size / 2 || c == size / 2
        }
    }

    /** Persen sel yang cocok dengan pola. Ubin 0 adalah kosong dan dilewati. */
    fun matchPercent(pattern: Pattern, board: List<Int>, size: Int): Int {
        var total = 0
        var ok = 0
        for ((i, tile) in board.withIndex()) {
            if (tile == 0) continue
            total++
            if ((tile % 2 == 0) == wantsEven(pattern, i, size)) ok++
        }
        return if (total == 0) 0 else ok * 100 / total
    }
}
