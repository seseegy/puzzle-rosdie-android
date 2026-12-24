package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.CenterProgress
import org.junit.Assert.assertTrue
import org.junit.Test

class CenterProgressTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(CenterProgress.centerCells(3) == listOf(4))
        assertTrue(CenterProgress.centerCells(4) == listOf(5, 6, 9, 10))
        assertTrue(CenterProgress.centerCells(2).isEmpty())
        assertTrue(CenterProgress.percent(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3) == 100)
        assertTrue(CenterProgress.percent(listOf(1, 2, 3, 4, 9, 6, 7, 8, 0), 3) == 0)
    }
}
