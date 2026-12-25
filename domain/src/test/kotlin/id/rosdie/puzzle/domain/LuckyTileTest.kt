package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.LuckyTile
import org.junit.Assert.assertTrue
import org.junit.Test

class LuckyTileTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(LuckyTile.luckyTile(10, 8) == 3)
        assertTrue(LuckyTile.luckyTile(0, 8) == 1)
        assertTrue(LuckyTile.luckyTile(5, 0) == -1)
        assertTrue(LuckyTile.bonus(3, 10, 8) == 75)
        assertTrue(LuckyTile.bonus(4, 10, 8) == 0)
        assertTrue(LuckyTile.isLucky(3, 10, 8) && !LuckyTile.isLucky(4, 10, 8))
    }
}
