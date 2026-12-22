package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.DailyReminderPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class DailyReminderPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(DailyReminderPlan.isQuietHour(23))
        assertTrue(!DailyReminderPlan.isQuietHour(9))
        assertTrue(DailyReminderPlan.safeHour(23) == 7)
        assertTrue(DailyReminderPlan.safeHour(18) == 18)
        assertTrue(DailyReminderPlan.shouldRemind(18, 17, solvedToday = false, remindedToday = false))
        assertTrue(!DailyReminderPlan.shouldRemind(18, 17, solvedToday = true, remindedToday = false))
        assertTrue(DailyReminderPlan.minutesUntil(16, 30, 17) == 30)
        assertTrue(DailyReminderPlan.minutesUntil(18, 0, 17) == 23 * 60)
    }
}
