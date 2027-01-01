package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.DailyTargetRingPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class DailyTargetRingPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(DailyTargetRingPlan.degrees(1, 4) == 90)
        assertTrue(DailyTargetRingPlan.degrees(4, 4) == 360)
        assertTrue(DailyTargetRingPlan.degrees(9, 4) == 360)
        assertTrue(DailyTargetRingPlan.isFull(4, 4))
    }
}
