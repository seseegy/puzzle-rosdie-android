package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TilePairBonus
import org.junit.Assert.assertTrue
import org.junit.Test

class TilePairBonusTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TilePairBonus.pairs(listOf(1,2,3,4,5,6,7,8,0),3) == 5)
        assertTrue(TilePairBonus.points(listOf(1,2,3,0),2) == 20)
        assertTrue(TilePairBonus.hasPair(listOf(1,2,3,0),2))
        assertTrue(!TilePairBonus.hasPair(listOf(2,1,3,0),2))
    }
}
