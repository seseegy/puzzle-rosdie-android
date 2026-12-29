package id.rosdie.puzzle.domain.model

/** Harga tema: koin untuk membuka tema ubin. */
object ThemePricePlan {
    fun price(tier: Int): Int = when {
        tier <= 0 -> 0; tier == 1 -> 100; tier == 2 -> 250; else -> 500
    }
    fun canAfford(coins: Int, tier: Int): Boolean = coins >= price(tier)
    fun shortfall(coins: Int, tier: Int): Int = (price(tier) - coins.coerceAtLeast(0)).coerceAtLeast(0)
}
