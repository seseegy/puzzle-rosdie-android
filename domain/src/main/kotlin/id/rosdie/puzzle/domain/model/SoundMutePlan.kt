package id.rosdie.puzzle.domain.model

/** Bisukan suara: volume akhir dari status bisu. */
object SoundMutePlan {
    fun effectiveVolume(muted: Boolean, volume: Int): Int =
        if (muted) 0 else volume.coerceIn(0, 100)
    fun shouldPlay(muted: Boolean, volume: Int): Boolean = effectiveVolume(muted, volume) > 0
    fun label(muted: Boolean, volume: Int): String = when {
        muted -> "MUTED"; volume <= 0 -> "SILENT"; else -> "ON"
    }
}
