package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SoundTempo
import org.junit.Assert.assertTrue
import org.junit.Test

class SoundTempoTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SoundTempo.bpm(0) == 60)
        assertTrue(SoundTempo.bpm(200) == 180)
        assertTrue(SoundTempo.intervalMs(0) == 1000)
        assertTrue(SoundTempo.zone(10) == "calm")
        assertTrue(SoundTempo.zone(80) == "fever")
        assertTrue(SoundTempo.shouldAccent(20, 40))
        assertTrue(!SoundTempo.shouldAccent(20, 30))
    }
}
