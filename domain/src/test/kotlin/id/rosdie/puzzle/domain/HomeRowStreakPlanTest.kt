package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.HomeRowStreakPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class HomeRowStreakPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(HomeRowStreakPlan.topStreak(listOf(true,true,false)) == 2)
        assertTrue(HomeRowStreakPlan.points(listOf(true,true,true)) == 150)
        assertTrue(HomeRowStreakPlan.topStreak(listOf(false,true)) == 0)
        assertTrue(HomeRowStreakPlan.label(listOf(true,true,true)) == "STRONG")
    }
}
