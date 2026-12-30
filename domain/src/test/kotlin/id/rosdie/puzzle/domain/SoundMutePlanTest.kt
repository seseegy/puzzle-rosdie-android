package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SoundMutePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class SoundMutePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SoundMutePlan.effectiveVolume(true, 80) == 0)
        assertTrue(SoundMutePlan.effectiveVolume(false, 80) == 80)
        assertTrue(!SoundMutePlan.shouldPlay(true, 80))
        assertTrue(SoundMutePlan.label(false, 50) == "ON")
    }
}
