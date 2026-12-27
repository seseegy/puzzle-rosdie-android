package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.RowPairBonus
import org.junit.Assert.assertTrue
import org.junit.Test

class RowPairBonusTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(RowPairBonus.completeRows(listOf(1,2,3,4,5,6,7,8,0),3) == listOf(0,1,2))
        assertTrue(RowPairBonus.pairs(listOf(1,2,3,4,5,6,7,8,0),3) == 2)
        assertTrue(RowPairBonus.points(listOf(1,2,3,4,5,6,7,8,0),3) == 160)
        assertTrue(RowPairBonus.pairs(listOf(1,2,3,9,5,6,7,8,0),3) == 0)
    }
}
