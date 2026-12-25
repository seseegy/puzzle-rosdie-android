package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.RestReminder
import org.junit.Assert.assertTrue
import org.junit.Test

class RestReminderTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(RestReminder.shouldRest(45) && !RestReminder.shouldRest(44))
        assertTrue(RestReminder.minutesUntilRest(30) == 15)
        assertTrue(RestReminder.minutesUntilRest(60) == 0)
        assertTrue(RestReminder.restMinutes(100) == 15)
        assertTrue(RestReminder.restMinutes(50) == 5)
        assertTrue(RestReminder.label(10) == "PLAY")
    }
}
