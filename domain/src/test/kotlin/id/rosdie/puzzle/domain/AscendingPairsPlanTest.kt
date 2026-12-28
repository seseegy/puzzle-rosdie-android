package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.AscendingPairsPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class AscendingPairsPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(AscendingPairsPlan.pairs(listOf(1,2,3,4,5,6,7,8,0),3) == 5)
        assertTrue(AscendingPairsPlan.points(listOf(1,2,3,4,5,6,7,8,0),3) == 50)
        assertTrue(AscendingPairsPlan.isOrdered(listOf(1,2,3,0),2))
        assertTrue(AscendingPairsPlan.pairs(listOf(3,2,1,0),2) == 0)
    }
}
