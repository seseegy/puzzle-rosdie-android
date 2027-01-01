package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.CoinSaverPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class CoinSaverPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(CoinSaverPlan.tier(1000) == "GOLD")
        assertTrue(CoinSaverPlan.tier(100) == "BRONZE")
        assertTrue(CoinSaverPlan.bonusPercent(500) == 10)
        assertTrue(CoinSaverPlan.bonusPercent(0) == 0)
    }
}
