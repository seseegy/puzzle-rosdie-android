package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.HomeRunLength
import org.junit.Assert.assertTrue
import org.junit.Test

class HomeRunLengthTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(HomeRunLength.longest(listOf(1,2,3,4,5,6,7,8,0)) == 8)
        assertTrue(HomeRunLength.longest(listOf(1,2,9,4,5,6,9,8,0)) == 3)
        assertTrue(HomeRunLength.points(listOf(1,2,3,0)) == 60)
        assertTrue(HomeRunLength.label(listOf(2,1,3,0)) == "SHORT")
    }
}
