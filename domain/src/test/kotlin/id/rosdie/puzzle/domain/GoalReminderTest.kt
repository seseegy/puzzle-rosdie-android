package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.GoalReminder
import org.junit.Assert.assertTrue
import org.junit.Test

class GoalReminderTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(GoalReminder.shouldRemind(10, false, false))
        assertTrue(!GoalReminder.shouldRemind(10, true, false))
        assertTrue(!GoalReminder.shouldRemind(22, false, false))
        assertTrue(!GoalReminder.shouldRemind(10, false, true))
        assertTrue(GoalReminder.nextHour(7, false) == 9)
        assertTrue(GoalReminder.nextHour(22, false) == -1)
        assertTrue(GoalReminder.isQuietHour(23) && !GoalReminder.isQuietHour(12))
    }
}
