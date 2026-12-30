package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.RowShiftPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class RowShiftPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(RowShiftPlan.targetIndex(1, 3, 1) == 2)
        assertTrue(RowShiftPlan.targetIndex(2, 3, 1) == 0)
        assertTrue(RowShiftPlan.targetIndex(4, 3, -1) == 3)
        assertTrue(RowShiftPlan.isWrap(2, 3, 1))
    }
}
