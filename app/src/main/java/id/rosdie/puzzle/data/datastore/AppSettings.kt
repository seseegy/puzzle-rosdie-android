package id.rosdie.puzzle.data.datastore

import id.rosdie.puzzle.domain.model.Difficulty
import id.rosdie.puzzle.domain.model.HapticStyle
import id.rosdie.puzzle.domain.model.ImageFilter
import id.rosdie.puzzle.domain.model.TileTheme

enum class ThemeMode { LIGHT, DARK, SYSTEM }

/** Tiga varian bunyi klik yang disintesis sendiri. */
enum class ClickSound { SOFT, WOOD, POP, RETRO }

enum class AnimationSpeed(val stiffnessFactor: Float) {
    SLOW(0.5f),
    NORMAL(1f),
    FAST(2f),
}

data class AppSettings(
    val difficulty: Difficulty = Difficulty.NORMAL,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val dynamicColor: Boolean = false,
    val soundEnabled: Boolean = true,
    val soundVolume: Float = 0.7f,
    val clickSound: ClickSound = ClickSound.SOFT,
    val hapticsEnabled: Boolean = true,
    val hapticStrength: Float = 0.6f,
    val hapticStyle: HapticStyle = HapticStyle.STANDARD,
    val animationSpeed: AnimationSpeed = AnimationSpeed.NORMAL,
    val showReference: Boolean = true,
    val aiSpeedMs: Int = DEFAULT_AI_SPEED_MS,
    /** Fanfare + pola getar menang. */
    val winCelebration: Boolean = true,
    /** Mode Zen: sembunyikan timer dan penghitung langkah selama bermain. */
    val zenMode: Boolean = false,
    /** Mode Buta: sembunyikan angka tile setelah langkah pertama. */
    val blindMode: Boolean = false,
    /** Nada klik naik mengikuti kemajuan papan (tangga pentatonik). */
    val musicalFeedback: Boolean = true,
    /** Tema warna tile angka. */
    val tileTheme: TileTheme = TileTheme.CLASSIC,
    /** Nomor kecil di pojok tile mode gambar. */
    val imageNumbers: Boolean = true,
    /** Filter tampilan tile mode gambar. */
    val imageFilter: ImageFilter = ImageFilter.NONE,
    /** Rekor Tantangan Mingguan: kunci minggu dan langkah terbaik. */
    val weeklyBestWeek: Int = 0,
    val weeklyBestMoves: Int = 0,
) {
    companion object {
        const val MIN_AI_SPEED_MS = 50
        const val MAX_AI_SPEED_MS = 1000
        const val DEFAULT_AI_SPEED_MS = 300
    }
}
