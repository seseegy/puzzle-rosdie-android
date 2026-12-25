package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.WeeklySeed
import org.junit.Assert.assertTrue
import org.junit.Test

class WeeklySeedTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(WeeklySeed.seed(2026, 52) == WeeklySeed.seed(2026, 52))
        assertTrue(WeeklySeed.seed(2026, 52) != WeeklySeed.seed(2026, 51))
        assertTrue(WeeklySeed.code(2026, 52).length == 5)
        assertTrue(WeeklySeed.seed(2026, 99) == WeeklySeed.seed(2026, 53))
        assertTrue(WeeklySeed.sameWeek(2026, 52, 2026, 52) && !WeeklySeed.sameWeek(2026, 52, 2027, 52))
    }
}
