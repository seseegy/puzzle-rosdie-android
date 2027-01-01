package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.WeeklyTargetRingPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class WeeklyTargetRingPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(WeeklyTargetRingPlan.percent(7, 14) == 50)
        assertTrue(WeeklyTargetRingPlan.percent(20, 14) == 100)
        assertTrue(WeeklyTargetRingPlan.remaining(7, 14) == 7)
        assertTrue(WeeklyTargetRingPlan.remaining(20, 14) == 0)
    }
}
