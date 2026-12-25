package id.rosdie.puzzle.domain.model

/** Peringkat podium: posisi skor baru di antara rekor lama. */
object PodiumRank {

    /** Peringkat skor, mulai 1. Rekor lama urut turun. */
    fun rank(score: Int, records: List<Int>): Int =
        records.count { it > score } + 1

    /** Benar bila masuk tiga besar. */
    fun isPodium(score: Int, records: List<Int>): Boolean =
        rank(score, records) <= 3

    /** Label medali untuk peringkat. */
    fun medal(score: Int, records: List<Int>): String = when (rank(score, records)) {
        1 -> "GOLD"
        2 -> "SILVER"
        3 -> "BRONZE"
        else -> "NONE"
    }

    /** Skor yang harus dilewati untuk naik satu peringkat. */
    fun pointsToNextRank(score: Int, records: List<Int>): Int {
        val above = records.filter { it > score }.minOrNull() ?: return 0
        return above - score + 1
    }
}
