package id.rosdie.puzzle.domain.model

/** Ringkasan sesi: gabungkan hasil beberapa permainan dalam satu sesi. */
object SessionSummary {

    data class Game(val moves: Int, val elapsedMs: Long, val solved: Boolean, val stars: Int)

    data class Summary(
        val games: Int,
        val solved: Int,
        val totalMoves: Int,
        val totalMs: Long,
        val bestStars: Int,
        val avgMovesPerSolved: Float,
    )

    fun summarize(games: List<Game>): Summary {
        val solvedGames = games.filter { it.solved }
        val avg = if (solvedGames.isEmpty()) 0f
            else solvedGames.sumOf { it.moves }.toFloat() / solvedGames.size
        return Summary(
            games = games.size,
            solved = solvedGames.size,
            totalMoves = games.sumOf { it.moves },
            totalMs = games.sumOf { it.elapsedMs },
            bestStars = games.maxOfOrNull { it.stars } ?: 0,
            avgMovesPerSolved = avg,
        )
    }

    /** Persentase kemenangan sesi 0..100. */
    fun winPercent(games: List<Game>): Int =
        if (games.isEmpty()) 0 else games.count { it.solved } * 100 / games.size
}
