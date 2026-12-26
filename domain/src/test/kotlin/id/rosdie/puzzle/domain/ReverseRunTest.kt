package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ReverseRun
import org.junit.Assert.assertTrue
import org.junit.Test

class ReverseRunTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ReverseRun.longest(listOf(5,4,3,1,2,0)) == 3)
        assertTrue(ReverseRun.longest(listOf(8,7,6,5,0)) == 4)
        assertTrue(ReverseRun.warning(listOf(8,7,6,5,0)))
        assertTrue(ReverseRun.label(listOf(1,2,3,0)) == "OK")
    }
}
