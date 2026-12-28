package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BottomEdgeRun
import org.junit.Assert.assertTrue
import org.junit.Test

class BottomEdgeRunTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BottomEdgeRun.bottomHome(listOf(1,2,3,4,5,6,7,8,0),3) == 3)
        assertTrue(BottomEdgeRun.points(listOf(1,2,3,4,5,6,7,8,0),3) == 90)
        assertTrue(BottomEdgeRun.isFullBottom(listOf(2,1,3,0),2))
        assertTrue(!BottomEdgeRun.isFullBottom(listOf(1,2,0,3),2))
    }
}
