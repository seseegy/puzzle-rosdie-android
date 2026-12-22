package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.GravityMode
import org.junit.Assert.assertEquals
import org.junit.Test

class GravityModeTest {
    @Test
    fun `tiles fall down`() {
        // 2x2: column 0 has 1 over blank, column 1 has blank over 2
        assertEquals(listOf(0, 0, 1, 2), GravityMode.apply(listOf(1, 0, 0, 2), 2))
    }

    @Test
    fun `full board stays and moved count`() {
        assertEquals(listOf(1, 2, 3, 4), GravityMode.apply(listOf(1, 2, 3, 4), 2))
        assertEquals(2, GravityMode.movedCount(listOf(1, 0, 0, 2), 2))
        assertEquals(listOf(1, 2), GravityMode.apply(listOf(1, 2), 3))
    }
}
