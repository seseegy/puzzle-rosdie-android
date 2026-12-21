package id.rosdie.puzzle.domain.model

/** Tangga nada: petakan kemajuan papan ke nada tangga nada pilihan. */
object SoundScales {

    enum class Scale(val semitones: List<Int>) {
        PENTATONIC(listOf(0, 2, 4, 7, 9)),
        MAJOR(listOf(0, 2, 4, 5, 7, 9, 11)),
        MINOR(listOf(0, 2, 3, 5, 7, 8, 10)),
    }

    /** Semitone untuk langkah kemajuan [step] (naik oktaf setelah tangga habis). */
    fun semitoneAt(scale: Scale, step: Int): Int {
        val n = scale.semitones.size
        val idx = ((step % n) + n) % n
        val octave = if (step >= 0) step / n else -((-step + n - 1) / n)
        return scale.semitones[idx] + octave * 12
    }

    /** Frekuensi nada dari semitone terhadap A4 440 Hz. */
    fun frequencyHz(semitone: Int): Double = 440.0 * Math.pow(2.0, semitone / 12.0)

    /** Langkah nada dari jumlah tile benar. */
    fun stepFor(correctTiles: Int): Int = maxOf(0, correctTiles)
}
