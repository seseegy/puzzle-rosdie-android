package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BoardSymmetryBonus
import org.junit.Assert.assertTrue
import org.junit.Test

class BoardSymmetryBonusTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BoardSymmetryBonus.leftHome(listOf(1,2,3,4,5,6,7,8,0),3) == 3)
        assertTrue(BoardSymmetryBonus.rightHome(listOf(1,2,3,4,5,6,7,8,0),3) == 2)
        assertTrue(BoardSymmetryBonus.isBalanced(listOf(1,2,3,4,5,6,7,8,0),3))
        assertTrue(BoardSymmetryBonus.bonus(listOf(1,2,3,4,5,6,7,8,0),3) == 60)
    }
}
