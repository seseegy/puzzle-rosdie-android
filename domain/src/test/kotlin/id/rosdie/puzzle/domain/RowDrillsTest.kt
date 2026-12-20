package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.engine.PuzzleEngine
import id.rosdie.puzzle.domain.model.PuzzleState
import id.rosdie.puzzle.domain.model.RowDrills
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RowDrillsTest {

    @Test
    fun `drill rows stop before the last row`() {
        assertEquals(listOf(0, 1), RowDrills.drillRows(3))
        assertEquals(listOf(0, 1, 2, 3), RowDrills.drillRows(5))
        assertEquals(1, RowDrills.nextRow(0, 3))
        assertNull(RowDrills.nextRow(1, 3))
    }

    @Test
    fun `generated drills keep upper rows solved and stay solvable`() {
        for (size in 3..6) {
            for (row in RowDrills.drillRows(size)) {
                for (seed in listOf(1L, 42L, 777L)) {
                    val tiles = RowDrills.generate(size, row, seed)
                    assertEquals(size * size, tiles.size)
                    assertEquals((0 until size * size).toSet(), tiles.toSet())
                    for (above in 0 until row) {
                        assertTrue("size $size row $row seed $seed", RowDrills.isRowComplete(tiles, size, above))
                    }
                    assertFalse("target row must start incomplete", RowDrills.isRowComplete(tiles, size, row))
                    assertTrue(PuzzleEngine.isSolvable(PuzzleState.of(size, tiles)))
                    assertFalse(PuzzleState.of(size, tiles).isSolved)
                }
            }
        }
    }

    @Test
    fun `same seed gives the same drill`() {
        assertEquals(RowDrills.generate(4, 1, 99L), RowDrills.generate(4, 1, 99L))
    }

    @Test
    fun `row completion checks exact tiles`() {
        val solved = (1..8).toList() + 0
        assertTrue(RowDrills.isRowComplete(solved, 3, 0))
        assertTrue(RowDrills.isRowComplete(solved, 3, 1))
        assertFalse(RowDrills.isRowComplete(solved, 3, 2))
        assertFalse(RowDrills.isRowComplete(solved, 3, 3))
    }
}
