package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.GoalPaceYearPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class GoalPaceYearPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(GoalPaceYearPlan.neededPerDay(100, 40, 30) == 2)
        assertTrue(GoalPaceYearPlan.neededPerDay(100, 100, 30) == 0)
        assertTrue(GoalPaceYearPlan.onPace(365, 100, 100))
        assertTrue(!GoalPaceYearPlan.onPace(365, 10, 100))
    }
}
