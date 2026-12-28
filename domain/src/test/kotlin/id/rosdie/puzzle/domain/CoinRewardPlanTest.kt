package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.CoinRewardPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class CoinRewardPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(CoinRewardPlan.coins(500, 30) == 70)
        assertTrue(CoinRewardPlan.coins(500, 90) == 50)
        assertTrue(CoinRewardPlan.label(70) == "MID")
        assertTrue(CoinRewardPlan.coins(0, 0) == 0)
    }
}
