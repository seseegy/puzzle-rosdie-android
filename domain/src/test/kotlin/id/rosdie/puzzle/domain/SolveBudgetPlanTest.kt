package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SolveBudgetPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class SolveBudgetPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SolveBudgetPlan.budget(3) == 60)
        assertTrue(SolveBudgetPlan.remaining(3, 25) == 35)
        assertTrue(SolveBudgetPlan.isOver(2, 13))
        assertTrue(SolveBudgetPlan.label(3, 55) == "TIGHT")
    }
}
