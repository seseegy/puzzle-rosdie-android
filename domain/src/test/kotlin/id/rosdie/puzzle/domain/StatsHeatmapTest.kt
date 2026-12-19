package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.StatsHeatmap
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class StatsHeatmapTest {

    @Test
    fun `empty and idle ranges stay at level zero`() {
        assertEquals(emptyList<Int>(), StatsHeatmap.levels(emptyList()))
        assertEquals(listOf(0, 0, 0), StatsHeatmap.levels(listOf(0, 0, 0)))
        assertEquals(0, StatsHeatmap.activeDays(listOf(0, 0)))
        assertEquals(0, StatsHeatmap.bestDayGames(emptyList()))
    }

    @Test
    fun `busiest day gets the top level`() {
        val levels = StatsHeatmap.levels(listOf(0, 1, 3, 10, 5))
        assertEquals(0, levels[0])
        assertEquals(4, levels[3])
        assertTrue(levels[1] in 1..3)
        assertTrue(levels[4] >= levels[2])
    }

    @Test
    fun `levels never decrease as games grow`() {
        val games = (0..20).toList()
        val levels = StatsHeatmap.levels(games)
        for (i in 1 until levels.size) {
            assertTrue("level dropped at $i", levels[i] >= levels[i - 1])
        }
        assertEquals(4, levels.last())
    }

    @Test
    fun `summary counts active days and totals`() {
        val days = listOf(0, 2, 0, 3, 1)
        assertEquals(3, StatsHeatmap.activeDays(days))
        assertEquals(6, StatsHeatmap.totalGames(days))
        assertEquals(3, StatsHeatmap.bestDayGames(days))
    }

    @Test
    fun `trailing run counts back from the last day`() {
        assertEquals(2, StatsHeatmap.trailingActiveRun(listOf(1, 0, 2, 3)))
        assertEquals(0, StatsHeatmap.trailingActiveRun(listOf(1, 2, 0)))
        assertEquals(3, StatsHeatmap.trailingActiveRun(listOf(1, 1, 1)))
        assertEquals(0, StatsHeatmap.trailingActiveRun(emptyList()))
    }
}
