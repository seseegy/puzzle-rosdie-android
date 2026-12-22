package id.rosdie.puzzle.domain.model

/** Volume suara per peristiwa: geser, pulang, menang, dan salah. */
data class MoveSoundVolume(
    val move: Float = 0.8f,
    val home: Float = 1.0f,
    val win: Float = 1.0f,
    val error: Float = 0.5f
) {
    enum class Event { MOVE, HOME, WIN, ERROR }

    fun volume(event: Event): Float = when (event) {
        Event.MOVE -> move
        Event.HOME -> home
        Event.WIN -> win
        Event.ERROR -> error
    }.coerceIn(0f, 1f)

    /** Salin dengan satu peristiwa diubah, nilai dibatasi 0..1. */
    fun withVolume(event: Event, value: Float): MoveSoundVolume {
        val v = value.coerceIn(0f, 1f)
        return when (event) {
            Event.MOVE -> copy(move = v)
            Event.HOME -> copy(home = v)
            Event.WIN -> copy(win = v)
            Event.ERROR -> copy(error = v)
        }
    }

    /** Benar bila semua peristiwa senyap. */
    fun isMuted(): Boolean = Event.entries.all { volume(it) == 0f }
}
