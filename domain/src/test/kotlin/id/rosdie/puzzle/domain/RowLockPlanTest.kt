package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.RowLockPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class RowLockPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(RowLockPlan.isRowComplete(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3, 0))
        assertTrue(RowLockPlan.isRowComplete(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3, 1))
        assertTrue(!RowLockPlan.isRowComplete(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3, 2))
        assertTrue(RowLockPlan.lockableRows(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3) == listOf(0, 1))
        assertTrue(RowLockPlan.lockPoints(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3) == 100)
        assertTrue(RowLockPlan.lockableRows(emptyList(), 3).isEmpty())
    }
}
