package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.FireworksRewardPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class FireworksRewardPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(FireworksRewardPlan.bursts(30) == 10)
        assertTrue(FireworksRewardPlan.bursts(300) == 20)
        assertTrue(FireworksRewardPlan.colors(30) == 3)
        assertTrue(FireworksRewardPlan.label(60) == "GRAND")
    }
}
