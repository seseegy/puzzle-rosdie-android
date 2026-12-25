package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.QuadrantProgress
import org.junit.Assert.assertTrue
import org.junit.Test

class QuadrantProgressTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(QuadrantProgress.quadrantOf(0, 4) == 0)
        assertTrue(QuadrantProgress.quadrantOf(3, 4) == 1)
        assertTrue(QuadrantProgress.quadrantOf(12, 4) == 2)
        assertTrue(QuadrantProgress.quadrantOf(15, 4) == 3)
        assertTrue(QuadrantProgress.correctIn(listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 0), 4, 0) == 4)
        assertTrue(QuadrantProgress.bestQuadrant(listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 0), 4) == 0)
    }
}
