package id.rosdie.puzzle.domain.model

/** Skor rival: kurva skor rival AI menurut waktu dan tingkat. */
object RivalScore {

    enum class Level { ROOKIE, PRO, MASTER }

    /** Poin per detik untuk tingkat rival. */
    fun pointsPerSecond(level: Level): Int = when (level) {
        Level.ROOKIE -> 4
        Level.PRO -> 8
        Level.MASTER -> 13
    }

    /** Skor rival setelah [elapsedMs], dengan lonjakan tiap 30 detik. */
    fun scoreAt(level: Level, elapsedMs: Long): Int {
        if (elapsedMs <= 0) return 0
        val seconds = (elapsedMs / 1000).toInt()
        val bursts = seconds / 30
        return seconds * pointsPerSecond(level) + bursts * 50
    }

    /** Selisih skor pemain terhadap rival. Positif berarti memimpin. */
    fun lead(playerScore: Int, level: Level, elapsedMs: Long): Int =
        playerScore - scoreAt(level, elapsedMs)
}
