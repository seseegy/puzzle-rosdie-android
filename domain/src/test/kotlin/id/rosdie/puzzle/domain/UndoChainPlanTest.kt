package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.UndoChainPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class UndoChainPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(UndoChainPlan.penalty(3) == 30)
        assertTrue(UndoChainPlan.penalty(0) == 0)
        assertTrue(UndoChainPlan.label(5) == "HEAVY")
        assertTrue(UndoChainPlan.label(1) == "CLEAN")
    }
}
