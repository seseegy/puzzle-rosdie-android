package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.StreakCalendar
import org.junit.Assert.assertTrue
import org.junit.Test

class StreakCalendarTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(StreakCalendar.currentStreak(setOf(10L, 11L, 12L), 12L) == 3)
        assertTrue(StreakCalendar.currentStreak(setOf(10L, 11L), 12L) == 2)
        assertTrue(StreakCalendar.currentStreak(setOf(10L), 12L) == 0)
        assertTrue(StreakCalendar.longestStreak(setOf(1L, 2L, 3L, 5L, 6L)) == 3)
        assertTrue(StreakCalendar.missedDays(setOf(11L, 12L), 12L, 4) == listOf(9L, 10L))
        assertTrue(StreakCalendar.adherencePercent(setOf(11L, 12L), 12L, 4) == 50)
    }
}
