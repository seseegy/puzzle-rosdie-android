package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.FocusStreak
import org.junit.Assert.assertTrue
import org.junit.Test

class FocusStreakTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(FocusStreak.currentStreak(listOf(true, false, true, true, true)) == 3)
        assertTrue(FocusStreak.currentStreak(listOf(true, true, false)) == 0)
        assertTrue(FocusStreak.bestStreak(listOf(true, true, false, true, true, true)) == 3)
        assertTrue(FocusStreak.bestStreak(emptyList()) == 0)
        assertTrue(FocusStreak.streakBonus(listOf(false, true, true)) == 20)
    }
}
