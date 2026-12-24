package id.rosdie.puzzle.domain.model

/** Rak piala: piala perunggu, perak, emas dari permainan selesai. */
object TrophyShelf {

    /** Nama piala untuk [finished] permainan selesai. */
    fun trophy(finished: Int): String = when {
        finished >= 500 -> "DIAMOND"
        finished >= 200 -> "GOLD"
        finished >= 50 -> "SILVER"
        finished >= 10 -> "BRONZE"
        else -> "NONE"
    }

    /** Permainan kurang untuk piala berikutnya, 0 bila sudah tertinggi. */
    fun toNext(finished: Int): Int {
        val steps = listOf(10, 50, 200, 500)
        val next = steps.firstOrNull { it > finished } ?: return 0
        return next - finished
    }

    /** Jumlah piala yang sudah terkumpul. */
    fun count(finished: Int): Int =
        listOf(10, 50, 200, 500).count { finished >= it }
}
