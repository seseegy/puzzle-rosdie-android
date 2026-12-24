package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TileCycleLength
import org.junit.Assert.assertTrue
import org.junit.Test

class TileCycleLengthTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TileCycleLength.longestCycle(listOf(2, 3, 1, 0)) == 3)
        assertTrue(TileCycleLength.longestCycle(listOf(2, 1, 3, 0)) == 2)
        assertTrue(TileCycleLength.longestCycle(listOf(1, 2, 3, 0)) == 0)
        assertTrue(TileCycleLength.misplaced(listOf(2, 1, 3, 0)) == 2)
        assertTrue(TileCycleLength.isSingleSwap(listOf(2, 1, 3, 0)))
        assertTrue(!TileCycleLength.isSingleSwap(listOf(2, 3, 1, 0)))
    }
}
