package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ReplaySpeed
import org.junit.Assert.assertTrue
import org.junit.Test

class ReplaySpeedTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ReplaySpeed.frameDelayMs(100) == 600)
        assertTrue(ReplaySpeed.frameDelayMs(200) == 300)
        assertTrue(ReplaySpeed.frameDelayMs(50) == 1200)
        assertTrue(ReplaySpeed.totalDurationMs(10, 200) == 3000)
        assertTrue(ReplaySpeed.label(200) == "2x")
        assertTrue(ReplaySpeed.nextSpeed(400) == 50)
        assertTrue(ReplaySpeed.nextSpeed(100) == 200)
    }
}
