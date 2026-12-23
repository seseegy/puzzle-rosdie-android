package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MoveSafety
import org.junit.Assert.assertTrue
import org.junit.Test

class MoveSafetyTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(MoveSafety.completedRows(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3) == 3)
        assertTrue(MoveSafety.completedRows(listOf(1, 2, 3, 4, 0, 6, 7, 8, 5), 3) == 1)
        assertTrue(!MoveSafety.isSafeMove(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3, 7))
        assertTrue(MoveSafety.isSafeMove(listOf(1, 2, 3, 4, 5, 6, 7, 0, 8), 3, 8))
        assertTrue(!MoveSafety.isSafeMove(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3, 0))
        assertTrue(MoveSafety.isAdjacentToBlank(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3, 5))
    }
}
