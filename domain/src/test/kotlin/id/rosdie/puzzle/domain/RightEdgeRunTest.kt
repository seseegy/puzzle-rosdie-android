package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.RightEdgeRun
import org.junit.Assert.assertTrue
import org.junit.Test

class RightEdgeRunTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(RightEdgeRun.rightHome(listOf(1,2,3,4,5,6,7,8,0),3) == 3)
        assertTrue(RightEdgeRun.points(listOf(1,2,3,4,5,6,7,8,0),3) == 90)
        assertTrue(RightEdgeRun.remaining(listOf(1,9,3,9,9,9,7,8,0),3) == 1)
        assertTrue(RightEdgeRun.rightHome(listOf(1,2,3,0),2) == 2)
    }
}
