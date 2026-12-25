package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BoardBalance
import org.junit.Assert.assertTrue
import org.junit.Test

class BoardBalanceTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BoardBalance.leftCorrect(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3) == 3)
        assertTrue(BoardBalance.rightCorrect(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3) == 2)
        assertTrue(BoardBalance.balance(listOf(1, 9, 3, 4, 9, 6, 7, 9, 0), 3) == 1)
        assertTrue(BoardBalance.isBalanced(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3))
        assertTrue(!BoardBalance.isBalanced(listOf(1, 9, 9, 4, 9, 9, 7, 9, 0), 3))
    }
}
