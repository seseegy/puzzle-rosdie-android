package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MinSwapsEstimate
import org.junit.Assert.assertTrue
import org.junit.Test

class MinSwapsEstimateTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(MinSwapsEstimate.misplaced(listOf(1, 2, 3, 0)) == 0)
        assertTrue(MinSwapsEstimate.misplaced(listOf(2, 1, 3, 0)) == 2)
        assertTrue(MinSwapsEstimate.lowerBound(listOf(2, 1, 3, 0)) == 1)
        assertTrue(MinSwapsEstimate.lowerBound(listOf(2, 3, 1, 0)) == 2)
        assertTrue(MinSwapsEstimate.label(listOf(1, 2, 3, 0)) == "solved")
        assertTrue(MinSwapsEstimate.label(listOf(2, 1, 3, 0)) == "close")
    }
}
