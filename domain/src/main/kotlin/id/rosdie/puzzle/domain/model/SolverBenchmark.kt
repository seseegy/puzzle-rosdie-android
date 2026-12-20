package id.rosdie.puzzle.domain.model

/** Satu sampel pengukuran solver pada papan saat ini. */
data class BenchmarkSample(
    val timeMs: Long,
    val iterations: Long,
    val moves: Int,
    val optimal: Boolean,
)

/** Ringkasan benchmark solver dari beberapa sampel. */
object SolverBenchmark {

    fun medianTimeMs(samples: List<BenchmarkSample>): Long? {
        if (samples.isEmpty()) return null
        val sorted = samples.map { it.timeMs }.sorted()
        val mid = sorted.size / 2
        return if (sorted.size % 2 == 1) sorted[mid] else (sorted[mid - 1] + sorted[mid]) / 2
    }

    fun bestTimeMs(samples: List<BenchmarkSample>): Long? = samples.minOfOrNull { it.timeMs }

    fun averageIterations(samples: List<BenchmarkSample>): Long =
        if (samples.isEmpty()) 0 else samples.sumOf { it.iterations } / samples.size

    fun fastestSample(samples: List<BenchmarkSample>): BenchmarkSample? = samples.minByOrNull { it.timeMs }

    /** Iterasi per detik untuk satu sampel (0 bila waktu nol). */
    fun iterationsPerSecond(sample: BenchmarkSample): Long =
        if (sample.timeMs <= 0) 0 else sample.iterations * 1000 / sample.timeMs
}
