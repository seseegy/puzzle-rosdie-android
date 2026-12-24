package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.StarThresholds
import org.junit.Assert.assertTrue
import org.junit.Test

class StarThresholdsTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(StarThresholds.moveLimit(40, 3) == 60)
        assertTrue(StarThresholds.moveLimit(40, 2) == 100)
        assertTrue(StarThresholds.moveLimit(40, 1) == 160)
        assertTrue(StarThresholds.starsFor(40, 60) == 3)
        assertTrue(StarThresholds.starsFor(40, 61) == 2)
        assertTrue(StarThresholds.starsFor(40, 161) == 0)
        assertTrue(StarThresholds.movesToNextStar(40, 70) == 10)
    }
}
