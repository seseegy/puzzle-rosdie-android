package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SeasonRewardPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class SeasonRewardPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SeasonRewardPlan.tier(650) == 3)
        assertTrue(SeasonRewardPlan.coins(650) == 150)
        assertTrue(SeasonRewardPlan.nextTierPoints(650) == 1000)
        assertTrue(SeasonRewardPlan.tier(50) == 0)
    }
}
