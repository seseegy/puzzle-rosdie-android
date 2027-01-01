package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BlankReturnPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BlankReturnPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BlankReturnPlan.distance(8, 3) == 0)
        assertTrue(BlankReturnPlan.distance(0, 3) == 4)
        assertTrue(BlankReturnPlan.bonus(8, 3) == 40)
        assertTrue(BlankReturnPlan.bonus(4, 3) == 0)
    }
}
