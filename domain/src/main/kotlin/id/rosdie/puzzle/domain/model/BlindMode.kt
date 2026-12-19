package id.rosdie.puzzle.domain.model

/**
 * Mode Buta: angka tile disembunyikan setelah langkah pertama, jadi pemain mengandalkan
 * ingatan dan posisi. Angka muncul lagi saat permainan selesai agar hasil bisa dilihat.
 * Panel acuan dan tombol Intip tetap bekerja seperti biasa.
 */
object BlindMode {

    /** True bila angka tile harus disembunyikan pada keadaan ini. */
    fun shouldHideNumbers(enabled: Boolean, moves: Int, finished: Boolean): Boolean =
        enabled && moves > 0 && !finished

    /** True bila mode buta sedang aktif menyembunyikan angka (untuk label status). */
    fun isActive(enabled: Boolean, moves: Int, finished: Boolean): Boolean =
        shouldHideNumbers(enabled, moves, finished)
}
