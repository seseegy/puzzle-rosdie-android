package id.rosdie.puzzle.domain.model

/** Pangkat kemenangan: dari pemula sampai legenda. */
object VictoryRank {

    /** Nama pangkat untuk [wins] kemenangan. */
    fun rank(wins: Int): String = when {
        wins >= 1000 -> "LEGEND"
        wins >= 500 -> "MASTER"
        wins >= 200 -> "EXPERT"
        wins >= 50 -> "SKILLED"
        wins >= 10 -> "PLAYER"
        else -> "BEGINNER"
    }

    /** Kemenangan kurang untuk pangkat berikutnya. */
    fun winsToNext(wins: Int): Int {
        val steps = listOf(10, 50, 200, 500, 1000)
        val next = steps.firstOrNull { it > wins } ?: return 0
        return next - wins
    }

    /** Tingkat pangkat, 1 sampai 6. */
    fun tier(wins: Int): Int =
        listOf(10, 50, 200, 500, 1000).count { wins >= it } + 1
}
