package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TimeBudgetPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class TimeBudgetPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TimeBudgetPlan.budgetSeconds(3) == 180)
        assertTrue(TimeBudgetPlan.remaining(3, 60) == 120)
        assertTrue(TimeBudgetPlan.percentUsed(3, 90) == 50)
        assertTrue(TimeBudgetPlan.remaining(2, 90) == 0)
    }
}
