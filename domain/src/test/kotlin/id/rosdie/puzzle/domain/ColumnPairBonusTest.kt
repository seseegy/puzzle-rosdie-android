package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ColumnPairBonus
import org.junit.Assert.assertTrue
import org.junit.Test

class ColumnPairBonusTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ColumnPairBonus.completeColumns(listOf(1,2,3,4,5,6,7,8,0),3) == listOf(0,1,2))
        assertTrue(ColumnPairBonus.pairs(listOf(1,2,3,4,5,6,7,8,0),3) == 2)
        assertTrue(ColumnPairBonus.points(listOf(1,2,3,4,5,6,7,8,0),3) == 160)
        assertTrue(ColumnPairBonus.pairs(listOf(1,9,3,4,5,6,7,8,0),3) == 0)
    }
}
