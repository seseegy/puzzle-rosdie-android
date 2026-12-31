package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.HintArrowPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class HintArrowPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(HintArrowPlan.direction(4, 1, 3) == "UP")
        assertTrue(HintArrowPlan.direction(4, 7, 3) == "DOWN")
        assertTrue(HintArrowPlan.direction(4, 3, 3) == "LEFT")
        assertTrue(HintArrowPlan.direction(4, 5, 3) == "RIGHT")
    }
}
