package id.rosdie.puzzle.ui.navigation

import id.rosdie.puzzle.data.repository.GameConfig
import id.rosdie.puzzle.domain.model.ChallengeType
import id.rosdie.puzzle.domain.model.GameMode
import kotlinx.serialization.Serializable

@Serializable
data object SplashRoute

@Serializable
data object HomeRoute

/** Permainan: lanjutkan simpanan, Puzzle Harian, atau puzzle baru dengan konfigurasi. */
@Serializable
data class GameRoute(
    val resume: Boolean = false,
    val daily: Boolean = false,
    val size: Int = 4,
    val mode: String = GameMode.NUMBERS.name,
    val imageId: String? = null,
    val challenge: String = ChallengeType.NORMAL.name,
    /** Kode seed dari SeedCode untuk acakan yang sama persis, null untuk acakan bebas. */
    val seedCode: String? = null,
    /** Dua pemain bergantian di satu papan. */
    val passAndPlay: Boolean = false,
    /** Kode tantangan dari ChallengeCode: papan persis plus target langkah. */
    val challengeCode: String? = null,
    /** Baris latihan RowDrills, -1 untuk permainan biasa. */
    val drillRow: Int = -1,
    /** Mode Maraton: papan berikutnya mulai otomatis setelah selesai. */
    val marathon: Boolean = false,
    /** Arsip Puzzle Harian: kunci tanggal yyyymmdd, 0 untuk bukan arsip. */
    val dailyDateKey: Int = 0,
    /** Tantangan Mingguan minggu berjalan. */
    val weekly: Boolean = false,
    /** Balapan hantu melawan solver. */
    val ghost: Boolean = false,
) {
    fun toConfig(): GameConfig = GameConfig(
        size = size,
        mode = GameMode.entries.firstOrNull { it.name == mode } ?: GameMode.NUMBERS,
        imageId = imageId,
        challenge = ChallengeType.entries.firstOrNull { it.name == challenge } ?: ChallengeType.NORMAL,
        dailyDate = null,
    )

    companion object {
        fun newGame(config: GameConfig, seedCode: String? = null, passAndPlay: Boolean = false, challengeCode: String? = null, drillRow: Int = -1, marathon: Boolean = false, ghost: Boolean = false) = GameRoute(
            size = config.size,
            mode = config.mode.name,
            imageId = config.imageId,
            challenge = config.challenge.name,
            seedCode = seedCode,
            passAndPlay = passAndPlay,
            challengeCode = challengeCode,
            drillRow = drillRow,
            marathon = marathon,
            ghost = ghost,
        )
    }
}

@Serializable
data object GalleryRoute

@Serializable
data object StatsRoute

@Serializable
data object HowToRoute

@Serializable
data object SettingsRoute
