package id.rosdie.puzzle.domain.model

/** Anggaran urungkan: mode tantangan membatasi jumlah urungkan. */
object UndoBudget {

    /** Batas urungkan per ukuran grid; -1 berarti tanpa batas. */
    fun limit(size: Int, challenge: Boolean): Int {
        if (!challenge) return -1
        return when (size) {
            2 -> 10
            3 -> 6
            4 -> 4
            5 -> 3
            6 -> 2
            else -> 4
        }
    }

    /** Sisa urungkan; -1 berarti tanpa batas. */
    fun remaining(size: Int, challenge: Boolean, used: Int): Int {
        val l = limit(size, challenge)
        return if (l < 0) -1 else maxOf(0, l - used)
    }

    /** Benar bila pemain boleh mengurungkan. */
    fun canUndo(size: Int, challenge: Boolean, used: Int): Boolean {
        val r = remaining(size, challenge, used)
        return r < 0 || r > 0
    }
}
