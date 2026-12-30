package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BoardBorderPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BoardBorderPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BoardBorderPlan.borderDp(2) == 4)
        assertTrue(BoardBorderPlan.borderDp(0) == 0)
        assertTrue(BoardBorderPlan.hasBorder(1))
        assertTrue(BoardBorderPlan.label(0) == "PLAIN")
    }
}
