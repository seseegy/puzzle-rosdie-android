package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.EveningQuestPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class EveningQuestPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(EveningQuestPlan.isEvening(20))
        assertTrue(!EveningQuestPlan.isEvening(10))
        assertTrue(EveningQuestPlan.reward(20, 2) == 30)
        assertTrue(EveningQuestPlan.label(10) == "CLOSED")
    }
}
