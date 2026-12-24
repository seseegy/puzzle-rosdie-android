package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BoardResetPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BoardResetPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BoardResetPlan.suggest(10, 6, 8, 0) == "KEEP_GOING")
        assertTrue(BoardResetPlan.suggest(400, 1, 15, 0) == "RESTART_SMALLER")
        assertTrue(BoardResetPlan.suggest(100, 1, 15, 25) == "USE_HINT")
        assertTrue(BoardResetPlan.suggest(200, 1, 15, 0) == "TAKE_BREAK")
        assertTrue(BoardResetPlan.shouldRestart(400, 1, 15))
        assertTrue(!BoardResetPlan.shouldRestart(400, 10, 15))
        assertTrue(BoardResetPlan.smallerSize(4) == 3 && BoardResetPlan.smallerSize(2) == 2)
    }
}
