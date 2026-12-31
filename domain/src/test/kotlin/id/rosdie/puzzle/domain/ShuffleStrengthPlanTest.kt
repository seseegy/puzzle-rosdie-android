package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ShuffleStrengthPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class ShuffleStrengthPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ShuffleStrengthPlan.level(120, 3) == 4)
        assertTrue(ShuffleStrengthPlan.level(10, 3) == 0)
        assertTrue(ShuffleStrengthPlan.label(120, 3) == "HARD")
        assertTrue(ShuffleStrengthPlan.label(60, 3) == "MIXED")
    }
}
