package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TileSparklePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class TileSparklePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TileSparklePlan.alphaPercent(0) == 100)
        assertTrue(TileSparklePlan.alphaPercent(2) == 50)
        assertTrue(TileSparklePlan.alphaPercent(9) == 0)
        assertTrue(TileSparklePlan.frames() == 4)
    }
}
