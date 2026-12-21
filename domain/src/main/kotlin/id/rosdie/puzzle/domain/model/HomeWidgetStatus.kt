package id.rosdie.puzzle.domain.model

/** Status widget layar utama: puzzle harian, rentetan, dan permainan aktif. */
object HomeWidgetStatus {

    enum class DailyState { NOT_STARTED, IN_PROGRESS, DONE }

    data class Snapshot(
        val daily: DailyState,
        val streakDays: Int,
        val hasActiveGame: Boolean,
        val activeMoves: Int,
    )

    /** Teks utama widget dari snapshot. */
    fun headline(s: Snapshot): String = when (s.daily) {
        DailyState.DONE -> "Puzzle harian selesai"
        DailyState.IN_PROGRESS -> "Puzzle harian berjalan"
        DailyState.NOT_STARTED -> "Puzzle harian menunggu"
    }

    /** Benar bila widget harus menampilkan ajakan bermain. */
    fun showPlayPrompt(s: Snapshot): Boolean = s.daily != DailyState.DONE || s.hasActiveGame

    /** Label rentetan, kosong bila rentetan nol. */
    fun streakLabel(s: Snapshot): String =
        if (s.streakDays <= 0) "" else "${s.streakDays} hari beruntun"

    /** Benar bila widget perlu diperbarui dari snapshot lama ke baru. */
    fun needsRefresh(old: Snapshot?, new: Snapshot): Boolean = old != new
}
