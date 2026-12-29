package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.DailyGoalPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class DailyGoalPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(DailyGoalPlan.target(1) == 3)
        assertTrue(DailyGoalPlan.target(6) == 5)
        assertTrue(DailyGoalPlan.remaining(1, 2) == 1)
        assertTrue(DailyGoalPlan.percent(6, 5) == 100)
    }
}
