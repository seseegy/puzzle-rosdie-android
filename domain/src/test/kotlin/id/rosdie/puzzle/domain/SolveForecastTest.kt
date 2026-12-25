package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SolveForecast
import org.junit.Assert.assertTrue
import org.junit.Test

class SolveForecastTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SolveForecast.secondsLeft(8, 8, 2.0) == 0)
        assertTrue(SolveForecast.secondsLeft(6, 8, 2.0) == 60)
        assertTrue(SolveForecast.secondsLeft(0, 8, 0.0) == -1)
        assertTrue(SolveForecast.label(8, 8, 2.0) == "DONE")
        assertTrue(SolveForecast.label(6, 8, 2.0) == "ALMOST")
        assertTrue(SolveForecast.label(0, 8, 0.5) == "LONG")
        assertTrue(SolveForecast.finishingSoon(7, 8, 2.0))
    }
}
