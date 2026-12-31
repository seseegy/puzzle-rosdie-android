package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BoardTiltPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BoardTiltPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BoardTiltPlan.tiltDegrees(1, 0) == 2)
        assertTrue(BoardTiltPlan.tiltDegrees(0, 1) == 1)
        assertTrue(BoardTiltPlan.tiltDegrees(0, 0) == 0)
        assertTrue(BoardTiltPlan.label(0, 0) == "FLAT")
    }
}
