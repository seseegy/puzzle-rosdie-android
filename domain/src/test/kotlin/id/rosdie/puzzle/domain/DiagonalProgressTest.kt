package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.DiagonalProgress
import org.junit.Assert.assertTrue
import org.junit.Test

class DiagonalProgressTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(DiagonalProgress.mainPercent(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3) == 100)
        assertTrue(DiagonalProgress.antiPercent(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3) == 100)
        assertTrue(DiagonalProgress.mainPercent(listOf(0, 2, 3, 4, 5, 6, 7, 8, 1), 3) == 33)
        assertTrue(DiagonalProgress.bothComplete(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3))
        assertTrue(!DiagonalProgress.bothComplete(listOf(0, 2, 3, 4, 5, 6, 7, 8, 1), 3))
    }
}
