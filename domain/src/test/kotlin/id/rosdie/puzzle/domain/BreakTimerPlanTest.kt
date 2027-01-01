package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BreakTimerPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BreakTimerPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BreakTimerPlan.breakMinutes(90) == 15)
        assertTrue(BreakTimerPlan.breakMinutes(30) == 5)
        assertTrue(BreakTimerPlan.breakMinutes(10) == 0)
        assertTrue(BreakTimerPlan.needsBreak(45))
    }
}
