package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BlankCornerBonus
import org.junit.Assert.assertTrue
import org.junit.Test

class BlankCornerBonusTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BlankCornerBonus.isCorner(0, 3) && BlankCornerBonus.isCorner(8, 3))
        assertTrue(!BlankCornerBonus.isCorner(4, 3))
        assertTrue(BlankCornerBonus.bonus(listOf(1, 2, 3, 0), 2) == 100)
        assertTrue(BlankCornerBonus.bonus(listOf(0, 2, 3, 1), 2) == 40)
        assertTrue(BlankCornerBonus.bonus(listOf(1, 2, 3, 4, 0, 6, 7, 8, 5), 3) == 0)
        assertTrue(BlankCornerBonus.isHome(listOf(1, 2, 3, 0), 2))
    }
}
