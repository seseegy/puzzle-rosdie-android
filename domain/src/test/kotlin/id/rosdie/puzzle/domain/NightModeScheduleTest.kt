package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.NightModeSchedule
import org.junit.Assert.assertTrue
import org.junit.Test

class NightModeScheduleTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(NightModeSchedule.isNight(20))
        assertTrue(NightModeSchedule.isNight(5))
        assertTrue(!NightModeSchedule.isNight(12))
        assertTrue(NightModeSchedule.themeName(12) == "DAY")
        assertTrue(NightModeSchedule.hoursUntilNight(12) == 7)
        assertTrue(NightModeSchedule.hoursUntilNight(20) == 0)
    }
}
