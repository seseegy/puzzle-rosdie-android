package id.rosdie.puzzle.domain.model

/** Tinjauan kesalahan: nilai tiap langkah dari perubahan jarak total. */
object MistakeReview {

    enum class Kind { GREAT, GOOD, NEUTRAL, MISTAKE, BLUNDER }

    /** Jenis langkah dari perubahan jarak: negatif berarti mendekat. */
    fun classify(distanceDelta: Int): Kind = when {
        distanceDelta <= -2 -> Kind.GREAT
        distanceDelta == -1 -> Kind.GOOD
        distanceDelta == 0 -> Kind.NEUTRAL
        distanceDelta == 1 -> Kind.MISTAKE
        else -> Kind.BLUNDER
    }

    /** Hitung jumlah tiap jenis dari daftar perubahan jarak. */
    fun summarize(deltas: List<Int>): Map<Kind, Int> =
        deltas.groupingBy { classify(it) }.eachCount()

    /** Persen langkah baik atau hebat, 0..100. */
    fun accuracy(deltas: List<Int>): Int {
        if (deltas.isEmpty()) return 100
        val good = deltas.count { classify(it) == Kind.GREAT || classify(it) == Kind.GOOD }
        return good * 100 / deltas.size
    }

    /** Indeks blunder terburuk, -1 bila tidak ada blunder. */
    fun worstIndex(deltas: List<Int>): Int {
        var worst = -1
        var worstDelta = 1
        for ((i, d) in deltas.withIndex()) {
            if (d > worstDelta) {
                worstDelta = d
                worst = i
            }
        }
        return worst
    }
}
