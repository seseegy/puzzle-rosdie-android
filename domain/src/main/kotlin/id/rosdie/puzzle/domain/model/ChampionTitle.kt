package id.rosdie.puzzle.domain.model

/** Gelar juara: gelar dari jumlah menang. */
object ChampionTitle {
    fun title(wins: Int): String = when {
        wins >= 500 -> "LEGEND"; wins >= 200 -> "CHAMPION"; wins >= 100 -> "MASTER"; wins >= 50 -> "EXPERT"; wins >= 10 -> "PLAYER"; else -> "ROOKIE"
    }
    fun winsToNext(wins: Int): Int = when {
        wins < 10 -> 10 - wins; wins < 50 -> 50 - wins; wins < 100 -> 100 - wins; wins < 200 -> 200 - wins; wins < 500 -> 500 - wins; else -> 0
    }
    fun isChampion(wins: Int): Boolean = wins >= 200
}
