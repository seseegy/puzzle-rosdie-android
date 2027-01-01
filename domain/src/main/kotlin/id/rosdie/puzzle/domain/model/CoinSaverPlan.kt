package id.rosdie.puzzle.domain.model

/** Tabungan koin: tingkat dari koin tersimpan. */
object CoinSaverPlan {
    fun tier(coins: Int): String = when { coins >= 1000 -> "GOLD"; coins >= 500 -> "SILVER"; coins >= 100 -> "BRONZE"; else -> "START" }
    fun bonusPercent(coins: Int): Int = when (tier(coins)) { "GOLD" -> 20; "SILVER" -> 10; "BRONZE" -> 5; else -> 0 }
}
