package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.AdaptiveDifficultyPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class AdaptiveDifficultyPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(AdaptiveDifficultyPlan.nextSize(3, 3, 0) == 4)
        assertTrue(AdaptiveDifficultyPlan.nextSize(6, 9, 0) == 6)
        assertTrue(AdaptiveDifficultyPlan.nextSize(3, 0, 3) == 2)
        assertTrue(AdaptiveDifficultyPlan.label(3, 0, 0) == "SAME")
    }
}
