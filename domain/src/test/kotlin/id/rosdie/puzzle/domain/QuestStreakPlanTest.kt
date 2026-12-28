package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.QuestStreakPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class QuestStreakPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(QuestStreakPlan.bonus(4) == 60)
        assertTrue(QuestStreakPlan.bonus(20) == 150)
        assertTrue(QuestStreakPlan.label(5) == "PRO")
        assertTrue(QuestStreakPlan.nextMilestone(3) == 5)
    }
}
