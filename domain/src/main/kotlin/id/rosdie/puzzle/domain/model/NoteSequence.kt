package id.rosdie.puzzle.domain.model

/** Urutan nada: tangga nada pentatonik dari jumlah ubin di rumah. */
object NoteSequence {

    private val scale = listOf(262, 294, 330, 392, 440, 523, 587, 659)

    /** Frekuensi nada untuk [home] ubin di rumah, dalam hertz. */
    fun frequencyHz(home: Int): Int =
        scale[home.coerceAtLeast(0) % scale.size]

    /** Benar bila nada ini nada tertinggi dalam tangga. */
    fun isTopNote(home: Int): Boolean =
        frequencyHz(home) == scale.last()

    /** Nada kemenangan: empat frekuensi naik. */
    fun winNotes(): List<Int> = listOf(523, 659, 784, 1047)
}
