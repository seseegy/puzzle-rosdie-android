package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TileJourney
import org.junit.Assert.assertTrue
import org.junit.Test

class TileJourneyTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TileJourney().record(3).record(3).record(5).stepsOf(3) == 2)
        assertTrue(TileJourney().record(3).record(3).record(5).busiest() == 3)
        assertTrue(TileJourney().record(0).totalSteps == 0)
        assertTrue(TileJourney().record(2).untouched(4) == listOf(1, 3, 4))
        assertTrue(kotlin.math.abs(TileJourney().record(1).record(1).record(2).average() - 1.5) < 0.001)
    }
}
