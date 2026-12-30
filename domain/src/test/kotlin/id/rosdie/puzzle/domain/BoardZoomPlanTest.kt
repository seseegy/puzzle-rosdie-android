package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BoardZoomPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BoardZoomPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BoardZoomPlan.zoomPercent(2) == 125)
        assertTrue(BoardZoomPlan.tileSizeDp(80, 2) == 100)
        assertTrue(BoardZoomPlan.tileSizeDp(80, 0) == 80)
        assertTrue(BoardZoomPlan.label(1) == "ZOOM")
    }
}
