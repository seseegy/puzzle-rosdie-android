package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.HomeStreak
import org.junit.Assert.assertTrue
import org.junit.Test

class HomeStreakTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(HomeStreak.streak(listOf(1,2,3,5,4,0)) == 3)
        assertTrue(HomeStreak.streak(listOf(2,1,3,0)) == 0)
        assertTrue(HomeStreak.points(listOf(1,2,3,0)) == 45)
        assertTrue(HomeStreak.label(listOf(1,2,3,4,0)) == "GOOD")
    }
}
