package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.FocusTimerPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class FocusTimerPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(FocusTimerPlan.remainingSeconds(60, 300) == 240)
        assertTrue(FocusTimerPlan.percent(150, 300) == 50)
        assertTrue(FocusTimerPlan.isDone(300, 300))
        assertTrue(!FocusTimerPlan.isDone(10, 300))
    }
}
