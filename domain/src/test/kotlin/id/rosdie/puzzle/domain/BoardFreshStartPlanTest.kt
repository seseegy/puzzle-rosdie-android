package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BoardFreshStartPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BoardFreshStartPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BoardFreshStartPlan.score(9, 3) == 100)
        assertTrue(BoardFreshStartPlan.score(0, 3) == 0)
        assertTrue(BoardFreshStartPlan.label(6, 3) == "FRESH")
        assertTrue(BoardFreshStartPlan.label(1, 3) == "EASY")
    }
}
