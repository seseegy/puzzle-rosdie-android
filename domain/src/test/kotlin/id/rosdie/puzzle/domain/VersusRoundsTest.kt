package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.VersusRounds
import org.junit.Assert.assertTrue
import org.junit.Test

class VersusRoundsTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(VersusRounds.roundWinner(50, 90, 60, 60) == VersusRounds.Winner.PLAYER_ONE)
        assertTrue(VersusRounds.roundWinner(50, 90, 50, 60) == VersusRounds.Winner.PLAYER_TWO)
        assertTrue(VersusRounds.roundWinner(50, 60, 50, 60) == VersusRounds.Winner.DRAW)
        assertTrue(VersusRounds.points(VersusRounds.Winner.DRAW, true) == 1)
        assertTrue(VersusRounds.points(VersusRounds.Winner.PLAYER_TWO, true) == 0)
        assertTrue(VersusRounds.isDecided(3, 0, 2))
        assertTrue(!VersusRounds.isDecided(2, 1, 2))
        assertTrue(VersusRounds.bestOf(4) == 5)
    }
}
