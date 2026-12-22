package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.PortalTiles
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PortalTilesTest {
    @Test
    fun `portal pair connects corners`() {
        assertEquals(0 to 15, PortalTiles.pair(4))
        assertEquals(15, PortalTiles.exitOf(0, 4))
        assertEquals(0, PortalTiles.exitOf(15, 4))
        assertEquals(5, PortalTiles.exitOf(5, 4))
        assertTrue(PortalTiles.isPortal(15, 4))
        assertFalse(PortalTiles.isPortal(5, 4))
    }

    @Test
    fun `portal shortens distance`() {
        // from 1 to 14 on 4x4: direct 5, via portal 1+1+1=3
        assertEquals(3, PortalTiles.distance(1, 14, 4))
        assertEquals(1, PortalTiles.distance(0, 1, 4))
    }
}
