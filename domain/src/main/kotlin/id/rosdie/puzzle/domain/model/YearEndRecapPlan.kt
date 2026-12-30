package id.rosdie.puzzle.domain.model

/** Rekap akhir tahun: skor dari selesai dan bintang setahun. */
object YearEndRecapPlan {
    fun score(solves: Int, stars: Int): Int = solves.coerceAtLeast(0) * 10 + stars.coerceAtLeast(0) * 5
    fun label(solves: Int, stars: Int): String = when {
        score(solves, stars) >= 1000 -> "LEGEND"
        score(solves, stars) >= 500 -> "PRO"
        score(solves, stars) >= 100 -> "ACTIVE"
        else -> "START"
    }
    fun solvesPerMonth(solves: Int): Int = solves.coerceAtLeast(0) / 12
}
