package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TileTrailFadePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class TileTrailFadePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TileTrailFadePlan.alphaPercent(0) == 100)
        assertTrue(TileTrailFadePlan.alphaPercent(3) == 40)
        assertTrue(TileTrailFadePlan.alphaPercent(9) == 0)
        assertTrue(TileTrailFadePlan.isVisible(4))
    }
}
