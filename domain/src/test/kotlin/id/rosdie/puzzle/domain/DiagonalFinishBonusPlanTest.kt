package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.DiagonalFinishBonusPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class DiagonalFinishBonusPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(DiagonalFinishBonusPlan.homeCount(listOf(1,2,3,4,5,6,7,8,0), 3) == 2)
        assertTrue(DiagonalFinishBonusPlan.bonus(listOf(1,2,3,4,5,6,7,8,0), 3) == 30)
        assertTrue(DiagonalFinishBonusPlan.homeCount(listOf(9,2,3,4,9,6,7,8,7), 3) == 0)
        assertTrue(DiagonalFinishBonusPlan.bonus(emptyList(), 3) == 0)
    }
}
