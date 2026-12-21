package id.rosdie.puzzle.domain.model

/** Slot simpan: tiga slot per mode. Slot menyimpan papan, langkah, dan waktu. */
data class SaveSlot(val board: List<Int>, val moves: Int, val elapsedMs: Long, val savedAtMs: Long)

object SaveSlots {
    const val MAX_SLOTS = 3

    /** Indeks slot kosong pertama, atau -1 bila semua terisi. */
    fun firstEmpty(slots: List<SaveSlot?>): Int {
        for (i in 0 until MAX_SLOTS) if (slots.getOrNull(i) == null) return i
        return -1
    }

    /** Slot yang harus ditimpa: kosong pertama, jika tidak ada maka yang paling lama. */
    fun targetSlot(slots: List<SaveSlot?>): Int {
        val empty = firstEmpty(slots)
        if (empty >= 0) return empty
        var oldest = 0
        for (i in 1 until MAX_SLOTS) {
            val t = slots.getOrNull(i)?.savedAtMs ?: Long.MAX_VALUE
            val o = slots.getOrNull(oldest)?.savedAtMs ?: Long.MAX_VALUE
            if (t < o) oldest = i
        }
        return oldest
    }

    /** Benar bila slot valid untuk disimpan. */
    fun isValid(slot: SaveSlot): Boolean =
        slot.board.isNotEmpty() && slot.moves >= 0 && slot.elapsedMs >= 0 && slot.savedAtMs > 0

    /** Jumlah slot terisi. */
    fun filledCount(slots: List<SaveSlot?>): Int = slots.take(MAX_SLOTS).count { it != null }
}
