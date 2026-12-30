package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.UndoPreviewPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class UndoPreviewPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(UndoPreviewPlan.previewSteps(10, 3) == 3)
        assertTrue(UndoPreviewPlan.previewSteps(2, 9) == 2)
        assertTrue(UndoPreviewPlan.targetMove(20, 10, 3) == 17)
        assertTrue(UndoPreviewPlan.label(0, 3) == "NONE")
    }
}
