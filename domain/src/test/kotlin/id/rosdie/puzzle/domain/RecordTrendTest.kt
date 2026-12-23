package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.RecordTrend
import org.junit.Assert.assertTrue
import org.junit.Test

class RecordTrendTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(RecordTrend.average(listOf(10, 20, 30)) == 20)
        assertTrue(RecordTrend.best(listOf(30, 10, 20)) == 10)
        assertTrue(RecordTrend.trend(listOf(100, 100, 80, 80)) == "improving")
        assertTrue(RecordTrend.trend(listOf(80, 80, 100, 100)) == "slowing")
        assertTrue(RecordTrend.trend(listOf(100, 100, 100, 100)) == "steady")
        assertTrue(RecordTrend.trend(listOf(100)) == "new")
        assertTrue(RecordTrend.improvementPercent(listOf(100, 80)) == 20)
    }
}
