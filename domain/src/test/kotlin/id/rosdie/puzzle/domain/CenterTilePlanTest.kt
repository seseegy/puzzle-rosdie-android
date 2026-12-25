package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.CenterTilePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class CenterTilePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(CenterTilePlan.centerCells(3) == listOf(4))
        assertTrue(CenterTilePlan.centerCells(4) == listOf(5, 6, 9, 10))
        assertTrue(CenterTilePlan.centerCells(2).isEmpty())
        assertTrue(CenterTilePlan.centerCorrect(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3) == 1)
        assertTrue(CenterTilePlan.isCenterDone(listOf(9, 9, 9, 9, 5, 9, 9, 9, 0), 3))
        assertTrue(!CenterTilePlan.isCenterDone(listOf(1, 2, 3, 4, 9, 6, 7, 8, 0), 3))
    }
}
