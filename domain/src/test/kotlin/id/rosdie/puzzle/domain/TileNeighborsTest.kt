package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TileNeighbors
import org.junit.Assert.assertTrue
import org.junit.Test

class TileNeighborsTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TileNeighbors.neighbors(0, 3) == listOf(1, 3))
        assertTrue(TileNeighbors.neighbors(4, 3) == listOf(1, 3, 5, 7))
        assertTrue(TileNeighbors.neighbors(8, 3) == listOf(5, 7))
        assertTrue(TileNeighbors.areNeighbors(4, 5, 3) && !TileNeighbors.areNeighbors(4, 8, 3))
        assertTrue(TileNeighbors.isCorner(0, 4) && !TileNeighbors.isCorner(5, 4))
        assertTrue(TileNeighbors.neighbors(9, 3).isEmpty())
    }
}
