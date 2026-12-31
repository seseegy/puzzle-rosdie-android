package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.HintGiftPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class HintGiftPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(HintGiftPlan.freeHints(25) == 2)
        assertTrue(HintGiftPlan.freeHints(99) == 5)
        assertTrue(HintGiftPlan.starsToNext(25) == 5)
        assertTrue(HintGiftPlan.starsToNext(50) == 0)
    }
}
