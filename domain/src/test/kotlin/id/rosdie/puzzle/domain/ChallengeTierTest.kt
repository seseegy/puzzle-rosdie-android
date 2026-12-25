package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ChallengeTier
import org.junit.Assert.assertTrue
import org.junit.Test

class ChallengeTierTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ChallengeTier.difficultyScore(4, 0, 0) == 40)
        assertTrue(ChallengeTier.difficultyScore(4, 80, 240) == 100)
        assertTrue(ChallengeTier.tier(2, 0, 0) == "EASY")
        assertTrue(ChallengeTier.tier(4, 80, 240) == "EXTREME")
        assertTrue(ChallengeTier.tier(5, 80, 0) == "HARD")
        assertTrue(ChallengeTier.multiplier(4, 80, 240) == 4)
    }
}
