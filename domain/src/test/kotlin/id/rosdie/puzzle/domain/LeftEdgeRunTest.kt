package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.LeftEdgeRun
import org.junit.Assert.assertTrue
import org.junit.Test

class LeftEdgeRunTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(LeftEdgeRun.leftHome(listOf(1,2,3,4,5,6,7,8,0),3) == 3)
        assertTrue(LeftEdgeRun.percent(listOf(1,9,9,4,9,9,9,9,0),3) == 66)
        assertTrue(LeftEdgeRun.isFullLeft(listOf(1,2,3,0),2))
        assertTrue(!LeftEdgeRun.isFullLeft(listOf(2,1,3,0),2))
    }
}
