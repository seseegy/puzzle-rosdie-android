package id.rosdie.puzzle.domain.model

/** Tren rekor: bandingkan separuh awal dan separuh akhir waktu selesai. */
object RecordTrend {

    /** Rata-rata waktu dalam detik. */
    fun average(timesSec: List<Int>): Int =
        if (timesSec.isEmpty()) 0 else timesSec.sum() / timesSec.size

    /** Waktu terbaik dalam detik, 0 bila kosong. */
    fun best(timesSec: List<Int>): Int = timesSec.minOrNull() ?: 0

    /** Arah tren: improving, steady, slowing, atau new. */
    fun trend(timesSec: List<Int>): String {
        if (timesSec.size < 4) return "new"
        val half = timesSec.size / 2
        val first = average(timesSec.take(half))
        val second = average(timesSec.drop(timesSec.size - half))
        return when {
            second * 100 < first * 95 -> "improving"
            second * 100 > first * 105 -> "slowing"
            else -> "steady"
        }
    }

    /** Persen perbaikan dari hasil pertama ke hasil terakhir. */
    fun improvementPercent(timesSec: List<Int>): Int {
        if (timesSec.size < 2 || timesSec.first() <= 0) return 0
        return (timesSec.first() - timesSec.last()) * 100 / timesSec.first()
    }
}
