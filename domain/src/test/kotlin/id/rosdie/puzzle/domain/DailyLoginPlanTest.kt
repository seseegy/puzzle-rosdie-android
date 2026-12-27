package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.DailyLoginPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class DailyLoginPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(DailyLoginPlan.rewardForDay(7) == 100)
        assertTrue(DailyLoginPlan.rewardForDay(1) == 10)
        assertTrue(DailyLoginPlan.cycleDay(8) == 1)
        assertTrue(DailyLoginPlan.cycleDay(0) == 0)
        assertTrue(DailyLoginPlan.weekTotal() == 240)
        assertTrue(DailyLoginPlan.isBigDay(7))
    }
}
