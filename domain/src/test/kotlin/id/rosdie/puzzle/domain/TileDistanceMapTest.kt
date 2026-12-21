package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TileDistanceMap
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TileDistanceMapTest {

    @Test
    fun `distances per cell`() {
        assertEquals(listOf(0, 0, 0, 0, 0, 0, 0, -1, 1), TileDistanceMap.distances(listOf(1, 2, 3, 4, 5, 6, 7, 0, 8), 3))
    }

    @Test
    fun `farthest tile`() {
        assertEquals(8, TileDistanceMap.farthestTile(listOf(1, 2, 3, 4, 5, 6, 7, 0, 8), 3))
        assertNull(TileDistanceMap.farthestTile(listOf(1, 2, 3, 0), 2))
    }

    @Test
    fun `count at distance`() {
        val b = listOf(2, 1, 3, 4, 5, 6, 7, 8, 0)
        assertEquals(2, TileDistanceMap.countAtDistance(b, 3, 1))
        assertEquals(6, TileDistanceMap.countAtDistance(b, 3, 0))
    }
}
