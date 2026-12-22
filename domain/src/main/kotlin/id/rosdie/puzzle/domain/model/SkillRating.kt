package id.rosdie.puzzle.domain.model

/** Peringkat keahlian: naik saat menang cepat, turun saat kalah. */
object SkillRating {

    const val START: Int = 1200
    const val MIN: Int = 400
    const val MAX: Int = 3000

    /** Harapan menang 0..1 melawan lawan berperingkat [opponent]. */
    fun expected(rating: Int, opponent: Int): Double {
        val diff = (opponent - rating).toDouble() / 400.0
        return 1.0 / (1.0 + kotlin.math.pow(10.0, diff))
    }

    /** Peringkat baru. Skor 1 menang, 0.5 seri, 0 kalah. */
    fun update(rating: Int, opponent: Int, score: Double, k: Int = 32): Int {
        val s = score.coerceIn(0.0, 1.0)
        val delta = k * (s - expected(rating, opponent))
        return (rating + delta).toInt().coerceIn(MIN, MAX)
    }

    /** Gelar dari peringkat. */
    fun title(rating: Int): String = when {
        rating < 1000 -> "rookie"
        rating < 1400 -> "solver"
        rating < 1800 -> "expert"
        rating < 2200 -> "master"
        else -> "grandmaster"
    }
}
