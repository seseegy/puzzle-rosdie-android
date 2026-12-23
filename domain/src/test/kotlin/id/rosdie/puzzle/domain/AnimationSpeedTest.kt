package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.AnimationSpeed
import org.junit.Assert.assertTrue
import org.junit.Test

class AnimationSpeedTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(AnimationSpeed.durationMs(3, 1) == 220)
        assertTrue(AnimationSpeed.durationMs(3, 2) == 110)
        assertTrue(AnimationSpeed.durationMs(3, 0) == 330)
        assertTrue(AnimationSpeed.durationMs(6, 1) == 160)
        assertTrue(AnimationSpeed.isSmooth(3, 1) && !AnimationSpeed.isSmooth(3, 0))
        assertTrue(AnimationSpeed.label(2) == "fast")
        assertTrue(AnimationSpeed.label(9) == "fast")
    }
}
