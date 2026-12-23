package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TileShadowDepth
import org.junit.Assert.assertTrue
import org.junit.Test

class TileShadowDepthTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TileShadowDepth.elevationDp(0) == 0)
        assertTrue(TileShadowDepth.elevationDp(1) == 2)
        assertTrue(TileShadowDepth.elevationDp(2) == 4)
        assertTrue(TileShadowDepth.elevationDp(5) == 8)
        assertTrue(TileShadowDepth.alphaPercent(3) == 40)
        assertTrue(TileShadowDepth.isLifted(1) && !TileShadowDepth.isLifted(0))
    }
}
