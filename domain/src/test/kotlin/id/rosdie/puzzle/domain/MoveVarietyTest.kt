package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MoveVariety
import org.junit.Assert.assertTrue
import org.junit.Test

class MoveVarietyTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(MoveVariety.distinctTiles(listOf(1, 2, 2, 3, 0)) == 3)
        assertTrue(MoveVariety.varietyPercent(listOf(1, 2, 3, 4), 8) == 50)
        assertTrue(MoveVariety.isVaried(listOf(1, 2, 3, 4, 5, 6), 8))
        assertTrue(!MoveVariety.isVaried(listOf(1, 1, 1), 8))
        assertTrue(MoveVariety.mostMoved(listOf(5, 2, 5, 5, 2)) == 5)
        assertTrue(MoveVariety.mostMoved(emptyList()) == -1)
    }
}
