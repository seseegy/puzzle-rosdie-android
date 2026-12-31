package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.UndoGiftPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class UndoGiftPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(UndoGiftPlan.freeUndos(6) == 2)
        assertTrue(UndoGiftPlan.freeUndos(30) == 4)
        assertTrue(UndoGiftPlan.freeUndos(2) == 0)
        assertTrue(UndoGiftPlan.label(3) == "GIFT")
    }
}
