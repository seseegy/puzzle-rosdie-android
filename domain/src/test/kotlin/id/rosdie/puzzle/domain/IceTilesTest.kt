package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.IceTiles
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class IceTilesTest {
    @Test
    fun `thaw timing`() {
        assertEquals(10, IceTiles.thawMoves(2))
        assertTrue(IceTiles.isFrozen(1, 4))
        assertFalse(IceTiles.isFrozen(1, 5))
        assertFalse(IceTiles.isFrozen(0, 0))
        assertEquals(3, IceTiles.movesLeft(2, 7))
        assertEquals(0, IceTiles.movesLeft(1, 99))
    }

    @Test
    fun `initial ice placement`() {
        assertEquals(mapOf(5 to 1, 10 to 1, 15 to 1), IceTiles.initialIce(4))
        assertEquals(emptyMap<Int, Int>(), IceTiles.initialIce(1))
    }
}
