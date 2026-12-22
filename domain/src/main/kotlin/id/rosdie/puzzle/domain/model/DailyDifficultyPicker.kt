package id.rosdie.puzzle.domain.model

/** Pemilih kesulitan harian: ukuran papan dan kedalaman acak per tingkat. */
object DailyDifficultyPicker {

    enum class Level { EASY, NORMAL, HARD, EXPERT }

    fun boardSize(level: Level): Int = when (level) {
        Level.EASY -> 3
        Level.NORMAL -> 4
        Level.HARD -> 5
        Level.EXPERT -> 6
    }

    fun scrambleMoves(level: Level): Int = when (level) {
        Level.EASY -> 40
        Level.NORMAL -> 90
        Level.HARD -> 160
        Level.EXPERT -> 260
    }

    /** Benih harian: sama untuk semua pemain pada tanggal dan tingkat yang sama. */
    fun seed(epochDay: Long, level: Level): Long = epochDay * 31L + level.ordinal * 7919L

    /** Tingkat yang disarankan dari rata-rata langkah pemain. */
    fun recommended(avgMoves: Int): Level = when {
        avgMoves <= 0 -> Level.NORMAL
        avgMoves < 60 -> Level.HARD
        avgMoves < 120 -> Level.NORMAL
        else -> Level.EASY
    }
}
