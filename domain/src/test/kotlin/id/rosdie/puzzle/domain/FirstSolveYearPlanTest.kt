package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.FirstSolveYearPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class FirstSolveYearPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(FirstSolveYearPlan.bonus(1) == 500)
        assertTrue(FirstSolveYearPlan.bonus(2) == 0)
        assertTrue(FirstSolveYearPlan.isFirst(1))
        assertTrue(FirstSolveYearPlan.label(0) == "WAITING")
    }
}
