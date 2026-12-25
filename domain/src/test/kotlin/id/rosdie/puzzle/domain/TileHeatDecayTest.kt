package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TileHeatDecay
import org.junit.Assert.assertTrue
import org.junit.Test

class TileHeatDecayTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TileHeatDecay.heat(0) == 100)
        assertTrue(TileHeatDecay.heat(2) == 60)
        assertTrue(TileHeatDecay.heat(9) == 0)
        assertTrue(TileHeatDecay.isHot(2) && !TileHeatDecay.isHot(4))
        assertTrue(TileHeatDecay.label(0) == "HOT")
        assertTrue(TileHeatDecay.label(3) == "WARM")
        assertTrue(TileHeatDecay.label(5) == "COLD")
    }
}
