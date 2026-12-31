package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BlankMoveOptionsPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BlankMoveOptionsPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BlankMoveOptionsPlan.options(0, 3) == 2)
        assertTrue(BlankMoveOptionsPlan.options(4, 3) == 4)
        assertTrue(BlankMoveOptionsPlan.options(1, 3) == 3)
        assertTrue(BlankMoveOptionsPlan.isCorner(8, 3))
    }
}
