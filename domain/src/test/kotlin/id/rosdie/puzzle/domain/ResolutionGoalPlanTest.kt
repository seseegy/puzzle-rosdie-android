package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ResolutionGoalPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class ResolutionGoalPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ResolutionGoalPlan.monthlyTarget(1) == 10)
        assertTrue(ResolutionGoalPlan.yearlyTarget(1) == 120)
        assertTrue(ResolutionGoalPlan.percent(1, 60) == 50)
        assertTrue(ResolutionGoalPlan.percent(0, 600) == 100)
    }
}
