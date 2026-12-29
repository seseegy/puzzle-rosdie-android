package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.WeeklyGoalPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class WeeklyGoalPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(WeeklyGoalPlan.target(0) == 10)
        assertTrue(WeeklyGoalPlan.target(5) == 20)
        assertTrue(WeeklyGoalPlan.remaining(0, 4) == 6)
        assertTrue(WeeklyGoalPlan.label(0, 10) == "DONE")
    }
}
