package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.AdaptiveRival
import org.junit.Assert.assertTrue
import org.junit.Test

class AdaptiveRivalTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(AdaptiveRival.nextLevel(80, 5) == 6)
        assertTrue(AdaptiveRival.nextLevel(30, 5) == 4)
        assertTrue(AdaptiveRival.nextLevel(55, 5) == 5)
        assertTrue(AdaptiveRival.nextLevel(90, 10) == 10)
        assertTrue(AdaptiveRival.nextLevel(10, 1) == 1)
        assertTrue(AdaptiveRival.moveIntervalMs(1) == 1120)
        assertTrue(AdaptiveRival.moveIntervalMs(10) == 400)
        assertTrue(AdaptiveRival.label(9) == "master")
    }
}
