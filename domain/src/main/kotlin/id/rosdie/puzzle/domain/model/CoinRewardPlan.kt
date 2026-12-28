package id.rosdie.puzzle.domain.model

/** Hadiah koin: poin akhir jadi koin belanja tema. */
object CoinRewardPlan {
    fun coins(score: Int, moves: Int): Int {
        val base = score.coerceAtLeast(0) / 10
        val save = if (moves in 1..40) 20 else 0
        return base + save
    }
    fun label(coins: Int): String = when {
        coins >= 100 -> "BIG"; coins >= 40 -> "MID"; coins >= 1 -> "SMALL"; else -> "NONE"
    }
}
