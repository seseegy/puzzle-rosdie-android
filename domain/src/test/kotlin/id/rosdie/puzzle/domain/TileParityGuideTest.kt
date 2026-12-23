package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TileParityGuide
import org.junit.Assert.assertTrue
import org.junit.Test

class TileParityGuideTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TileParityGuide.inversions(listOf(1, 2, 3, 0)) == 0)
        assertTrue(TileParityGuide.inversions(listOf(2, 1, 3, 0)) == 1)
        assertTrue(TileParityGuide.isSolvable(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3))
        assertTrue(!TileParityGuide.isSolvable(listOf(2, 1, 3, 4, 5, 6, 7, 8, 0), 3))
        assertTrue(TileParityGuide.isSolvable((1..15).toList() + 0, 4))
        assertTrue(!TileParityGuide.isSolvable((1..13).toList() + listOf(15, 14, 0), 4))
        assertTrue(TileParityGuide.blankRowFromBottom((1..15).toList() + 0, 4) == 1)
    }
}
