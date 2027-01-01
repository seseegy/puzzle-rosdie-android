package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SolveStreakRewardPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class SolveStreakRewardPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SolveStreakRewardPlan.reward(2) == 20)
        assertTrue(SolveStreakRewardPlan.reward(20) == 500)
        assertTrue(SolveStreakRewardPlan.label(10) == "FIRE")
        assertTrue(SolveStreakRewardPlan.label(0) == "NEW")
    }
}
