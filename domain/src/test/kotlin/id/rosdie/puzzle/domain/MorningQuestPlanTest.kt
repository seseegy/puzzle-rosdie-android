package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MorningQuestPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class MorningQuestPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(MorningQuestPlan.isMorning(8))
        assertTrue(!MorningQuestPlan.isMorning(15))
        assertTrue(MorningQuestPlan.reward(8, 1) == 30)
        assertTrue(MorningQuestPlan.reward(15, 1) == 0)
    }
}
