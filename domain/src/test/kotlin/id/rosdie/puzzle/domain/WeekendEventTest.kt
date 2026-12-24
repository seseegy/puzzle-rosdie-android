package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.WeekendEvent
import org.junit.Assert.assertTrue
import org.junit.Test

class WeekendEventTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(WeekendEvent.dayOfWeek(0L) == 3)
        assertTrue(WeekendEvent.isWeekend(2L))
        assertTrue(WeekendEvent.isWeekend(3L))
        assertTrue(!WeekendEvent.isWeekend(4L))
        assertTrue(WeekendEvent.points(50, 2L) == 100)
        assertTrue(WeekendEvent.points(50, 4L) == 50)
    }
}
