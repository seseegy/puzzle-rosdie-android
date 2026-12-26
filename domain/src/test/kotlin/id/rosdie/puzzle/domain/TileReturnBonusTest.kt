package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TileReturnBonus
import org.junit.Assert.assertTrue
import org.junit.Test

class TileReturnBonusTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TileReturnBonus.bonus(7) == 120)
        assertTrue(TileReturnBonus.bonus(2) == 40)
        assertTrue(TileReturnBonus.bonus(0) == 0)
        assertTrue(TileReturnBonus.isLongReturn(4))
        assertTrue(TileReturnBonus.label(1) == "SHORT")
    }
}
