package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.HintEfficiencyPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class HintEfficiencyPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(HintEfficiencyPlan.grade(0,50) == "MASTER")
        assertTrue(HintEfficiencyPlan.grade(2,100) == "SHARP")
        assertTrue(HintEfficiencyPlan.grade(10,100) == "GOOD")
        assertTrue(HintEfficiencyPlan.grade(30,100) == "LEARNING")
        assertTrue(HintEfficiencyPlan.isEfficient(2,100))
    }
}
