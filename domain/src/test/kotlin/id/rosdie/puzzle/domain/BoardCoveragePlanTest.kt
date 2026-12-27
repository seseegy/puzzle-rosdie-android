package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BoardCoveragePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BoardCoveragePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BoardCoveragePlan.percent(9,9) == 100)
        assertTrue(BoardCoveragePlan.percent(5,10) == 50)
        assertTrue(BoardCoveragePlan.remaining(5,10) == 5)
        assertTrue(BoardCoveragePlan.label(9,10) == "EXPLORED")
        assertTrue(BoardCoveragePlan.label(0,10) == "NEW")
    }
}
