package id.rosdie.puzzle.domain.model

/** Intip memori: lihat angka ubin sebentar, anggaran intip terbatas. */
data class MemoryPeek(val peeksLeft: Int = 3, val peekMs: Long = 1500) {

    fun canPeek(): Boolean = peeksLeft > 0

    /** Pakai satu intip. Hasil sama bila anggaran habis. */
    fun usePeek(): MemoryPeek = if (canPeek()) copy(peeksLeft = peeksLeft - 1) else this

    /** Tambah intip, maksimal 5. */
    fun refill(count: Int): MemoryPeek = copy(peeksLeft = (peeksLeft + count).coerceIn(0, 5))

    companion object {
        /** Anggaran awal menurut ukuran papan. */
        fun forSize(size: Int): MemoryPeek = when {
            size <= 3 -> MemoryPeek(5, 2000)
            size == 4 -> MemoryPeek(3, 1500)
            else -> MemoryPeek(2, 1000)
        }
    }
}
