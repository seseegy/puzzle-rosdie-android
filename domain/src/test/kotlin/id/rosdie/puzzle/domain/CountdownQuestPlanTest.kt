package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.CountdownQuestPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class CountdownQuestPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(CountdownQuestPlan.isOpen(3))
        assertTrue(!CountdownQuestPlan.isOpen(10))
        assertTrue(CountdownQuestPlan.reward(0, 2) == 90)
        assertTrue(CountdownQuestPlan.label(0) == "TODAY")
    }
}
