package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.HintCooldown
import org.junit.Assert.assertTrue
import org.junit.Test

class HintCooldownTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(HintCooldown.movesLeft(0) == 5)
        assertTrue(HintCooldown.movesLeft(5) == 0)
        assertTrue(HintCooldown.isReady(0, 0))
        assertTrue(!HintCooldown.isReady(3, 1))
        assertTrue(HintCooldown.isReady(5, 1))
        assertTrue(HintCooldown.percent(2) == 40)
    }
}
