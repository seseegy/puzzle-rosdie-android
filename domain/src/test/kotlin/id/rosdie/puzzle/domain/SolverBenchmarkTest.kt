package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BenchmarkSample
import id.rosdie.puzzle.domain.model.SolverBenchmark
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SolverBenchmarkTest {

    private fun sample(timeMs: Long, iterations: Long = 1000, moves: Int = 40) =
        BenchmarkSample(timeMs, iterations, moves, optimal = false)

    @Test
    fun `median handles odd and even counts`() {
        assertEquals(20L, SolverBenchmark.medianTimeMs(listOf(sample(10), sample(30), sample(20))))
        assertEquals(25L, SolverBenchmark.medianTimeMs(listOf(sample(10), sample(20), sample(30), sample(40))))
        assertNull(SolverBenchmark.medianTimeMs(emptyList()))
    }

    @Test
    fun `best and fastest agree`() {
        val samples = listOf(sample(50, 500), sample(20, 900), sample(35, 700))
        assertEquals(20L, SolverBenchmark.bestTimeMs(samples))
        assertEquals(900L, SolverBenchmark.fastestSample(samples)?.iterations)
        assertNull(SolverBenchmark.bestTimeMs(emptyList()))
    }

    @Test
    fun `averages and rates are safe`() {
        val samples = listOf(sample(100, 1000), sample(300, 3000))
        assertEquals(2000L, SolverBenchmark.averageIterations(samples))
        assertEquals(0L, SolverBenchmark.averageIterations(emptyList()))
        assertEquals(10_000L, SolverBenchmark.iterationsPerSecond(sample(100, 1000)))
        assertEquals(0L, SolverBenchmark.iterationsPerSecond(sample(0, 1000)))
    }
}
