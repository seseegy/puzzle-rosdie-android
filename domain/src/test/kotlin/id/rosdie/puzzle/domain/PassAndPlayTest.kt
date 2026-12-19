package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.PassAndPlay
import org.junit.Assert.assertEquals
import org.junit.Test

class PassAndPlayTest {

    @Test
    fun `turn alternates between the two players`() {
        assertEquals(2, PassAndPlay.nextPlayer(1))
        assertEquals(1, PassAndPlay.nextPlayer(2))
    }

    @Test
    fun `player one moves first`() {
        assertEquals(1, PassAndPlay.playerForActionIndex(0))
        assertEquals(2, PassAndPlay.playerForActionIndex(1))
        assertEquals(1, PassAndPlay.playerForActionIndex(2))
        assertEquals(2, PassAndPlay.playerForActionIndex(9))
    }

    @Test
    fun `winner made the solving move`() {
        assertEquals(1, PassAndPlay.winnerForActionCount(1))
        assertEquals(2, PassAndPlay.winnerForActionCount(2))
        assertEquals(1, PassAndPlay.winnerForActionCount(41))
        assertEquals(2, PassAndPlay.winnerForActionCount(42))
    }

    @Test
    fun `move share percent is bounded`() {
        assertEquals(50, PassAndPlay.moveSharePercent(10, 20))
        assertEquals(0, PassAndPlay.moveSharePercent(0, 20))
        assertEquals(100, PassAndPlay.moveSharePercent(20, 20))
        assertEquals(0, PassAndPlay.moveSharePercent(5, 0))
        assertEquals(33, PassAndPlay.moveSharePercent(1, 3))
    }

    @Test(expected = IllegalArgumentException::class)
    fun `invalid player is rejected`() {
        PassAndPlay.nextPlayer(3)
    }
}
