package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BombTile
import org.junit.Assert.assertEquals
import org.junit.Test

class BombTileTest {
    @Test
    fun `states follow board and timer`() {
        val bomb = BombTile(5, 3)
        assertEquals(BombTile.State.TICKING, bomb.state(listOf(1, 2, 3, 4, 6, 7, 8, 5, 0)))
        assertEquals(BombTile.State.DEFUSED, bomb.state(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0)))
        assertEquals(BombTile.State.EXPLODED, BombTile(5, 0).state(listOf(1, 2, 3, 4, 6, 7, 8, 5, 0)))
    }

    @Test
    fun `tick and bonus`() {
        assertEquals(2, BombTile(5, 3).tick().movesLeft)
        assertEquals(0, BombTile(5, 0).tick().movesLeft)
        assertEquals(60, BombTile(5, 3).defuseBonus())
        assertEquals(40, BombTile.forSize(4).movesLeft)
    }
}
