package id.rosdie.puzzle.domain.model

/** Misi harian: tiga misi per hari dari benih tanggal. */
object DailyQuest {

    enum class Kind { SOLVE_BOARDS, HOME_TILES, FAST_WIN, NO_HINT, DAILY_PUZZLE }

    data class Quest(val kind: Kind, val target: Int, val progress: Int = 0) {
        val done: Boolean get() = progress >= target
        fun advance(by: Int = 1): Quest = copy(progress = (progress + by).coerceIn(0, target))
    }

    /** Tiga misi untuk hari [epochDay], tetap untuk semua pemain. */
    fun questsFor(epochDay: Long): List<Quest> {
        val kinds = Kind.entries
        return (0 until 3).map { i ->
            val kind = kinds[((epochDay + i * 2) % kinds.size).toInt().let { if (it < 0) it + kinds.size else it }]
            Quest(kind, targetFor(kind))
        }
    }

    fun targetFor(kind: Kind): Int = when (kind) {
        Kind.SOLVE_BOARDS -> 3
        Kind.HOME_TILES -> 50
        Kind.FAST_WIN -> 1
        Kind.NO_HINT -> 2
        Kind.DAILY_PUZZLE -> 1
    }

    /** Hadiah koin bila semua misi selesai. */
    fun reward(quests: List<Quest>): Int =
        if (quests.isNotEmpty() && quests.all { it.done }) 100 else quests.count { it.done } * 20
}
