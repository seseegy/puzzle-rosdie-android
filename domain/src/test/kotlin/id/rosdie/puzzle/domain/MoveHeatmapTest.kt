package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MoveHeatmap
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class MoveHeatmapTest {

    @Test
    fun `frequencies count moves`() {
        assertEquals(mapOf(5 to 3, 2 to 1), MoveHeatmap.frequencies(listOf(5, 2, 5, 5)))
        assertEquals(emptyMap<Int, Int>(), MoveHeatmap.frequencies(emptyList()))
    }

    @Test
    fun `hottest tile and intensity`() {
        val moves = listOf(5, 2, 5, 5, 2)
        assertEquals(5, MoveHeatmap.hottest(moves))
        assertNull(MoveHeatmap.hottest(emptyList()))
        assertEquals(1f, MoveHeatmap.intensity(5, moves), 0.001f)
        assertEquals(2f / 3f, MoveHeatmap.intensity(2, moves), 0.001f)
        assertEquals(0f, MoveHeatmap.intensity(9, moves), 0.001f)
    }
}
