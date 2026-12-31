package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TileBouncePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class TileBouncePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TileBouncePlan.offsetDp(1) == 6)
        assertTrue(TileBouncePlan.offsetDp(4) == 0)
        assertTrue(TileBouncePlan.isDone(4))
        assertTrue(!TileBouncePlan.isDone(2))
    }
}
