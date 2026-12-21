package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ExportStats
import id.rosdie.puzzle.domain.model.ExportStats.Row
import org.junit.Assert.assertEquals
import org.junit.Test

class ExportStatsTest {

    @Test
    fun `csv has header and rows`() {
        val out = ExportStats.csv(listOf(
            Row("2026-12-21", 4, 80, 120_000, 3, true),
            Row("2026-12-20", 3, 45, 60_000, 2, true),
        ))
        val lines = out.split("\n")
        assertEquals(ExportStats.HEADER, lines[0])
        assertEquals("2026-12-21,4,80,120000,3,true", lines[1])
        assertEquals(3, lines.size)
    }

    @Test
    fun `commas in dates are escaped and filename is stable`() {
        assertEquals("a;b,3,1,1,1,false", ExportStats.csvLine(Row("a,b", 3, 1, 1, 1, false)))
        assertEquals("rosdie-stats-2026-12-21.csv", ExportStats.fileName("2026-12-21"))
        assertEquals(ExportStats.HEADER, ExportStats.csv(emptyList()))
    }
}
