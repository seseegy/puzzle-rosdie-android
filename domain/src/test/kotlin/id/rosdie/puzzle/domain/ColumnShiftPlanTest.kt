package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ColumnShiftPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class ColumnShiftPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ColumnShiftPlan.targetIndex(1, 3, 1) == 4)
        assertTrue(ColumnShiftPlan.targetIndex(7, 3, 1) == 1)
        assertTrue(ColumnShiftPlan.targetIndex(4, 3, -1) == 1)
        assertTrue(ColumnShiftPlan.isWrap(7, 3, 1))
    }
}
