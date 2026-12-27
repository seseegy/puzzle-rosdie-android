package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.UndoEfficiencyPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class UndoEfficiencyPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(UndoEfficiencyPlan.grade(0,80) == "PRECISE")
        assertTrue(UndoEfficiencyPlan.grade(4,100) == "STEADY")
        assertTrue(UndoEfficiencyPlan.grade(12,100) == "CAREFUL")
        assertTrue(UndoEfficiencyPlan.grade(40,100) == "REVISING")
        assertTrue(UndoEfficiencyPlan.isSteady(4,100))
    }
}
