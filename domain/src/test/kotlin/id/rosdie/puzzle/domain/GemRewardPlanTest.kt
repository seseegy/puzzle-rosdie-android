package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.GemRewardPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class GemRewardPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(GemRewardPlan.gems(3, 6) == 8)
        assertTrue(GemRewardPlan.gems(0, 0) == 0)
        assertTrue(GemRewardPlan.label(8) == "GOOD")
        assertTrue(GemRewardPlan.gems(3, 30) == 11)
    }
}
