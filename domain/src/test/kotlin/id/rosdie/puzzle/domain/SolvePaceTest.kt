package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SolvePace
import id.rosdie.puzzle.domain.model.SolvePace.Zone
import org.junit.Assert.assertEquals
import org.junit.Test

class SolvePaceTest {

    @Test
    fun `pace math`() {
        assertEquals(60f, SolvePace.movesPerMinute(30, 30_000), 0.01f)
        assertEquals(0f, SolvePace.movesPerMinute(0, 30_000), 0.01f)
        assertEquals(0f, SolvePace.movesPerMinute(30, 0), 0.01f)
    }

    @Test
    fun `zones`() {
        assertEquals(Zone.CALM, SolvePace.zone(5, 60_000))
        assertEquals(Zone.STEADY, SolvePace.zone(30, 60_000))
        assertEquals(Zone.FAST, SolvePace.zone(60, 60_000))
        assertEquals(Zone.BLAZING, SolvePace.zone(120, 60_000))
    }

    @Test
    fun `eta uses current pace`() {
        assertEquals(30_000L, SolvePace.etaMs(30, 30_000, 30))
        assertEquals(0L, SolvePace.etaMs(0, 0, 30))
    }
}
