package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BlockBonusPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BlockBonusPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BlockBonusPlan.fullBlocks(listOf(1,2,3,4,5,6,7,8,0),3) == 4)
        assertTrue(BlockBonusPlan.points(listOf(1,2,3,4,5,6,7,8,0),3) == 240)
        assertTrue(BlockBonusPlan.fullBlocks(listOf(1,2,3,0),2) == 1)
        assertTrue(BlockBonusPlan.fullBlocks(listOf(2,1,3,0),2) == 0)
    }
}
