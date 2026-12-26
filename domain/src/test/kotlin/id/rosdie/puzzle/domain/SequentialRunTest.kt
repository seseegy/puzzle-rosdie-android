package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SequentialRun
import org.junit.Assert.assertTrue
import org.junit.Test

class SequentialRunTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SequentialRun.longest(listOf(1,2,3,7,8,0)) == 3)
        assertTrue(SequentialRun.longest(emptyList()) == 0)
        assertTrue(SequentialRun.points(listOf(1,2,3,4,5,0)) == 50)
        assertTrue(SequentialRun.isLong(listOf(1,2,3,4,5,0)))
    }
}
