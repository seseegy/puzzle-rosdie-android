package id.rosdie.puzzle.ui.game

import androidx.compose.runtime.Immutable
import id.rosdie.puzzle.data.repository.Achievement
import id.rosdie.puzzle.data.repository.GameConfig
import id.rosdie.puzzle.data.repository.GridRecord
import id.rosdie.puzzle.domain.model.ChallengeType
import id.rosdie.puzzle.domain.model.ChallengeRules
import id.rosdie.puzzle.domain.model.GameMode
import id.rosdie.puzzle.domain.model.PuzzleState
import id.rosdie.puzzle.domain.model.BenchmarkSample
import id.rosdie.puzzle.domain.model.SurvivalRules
import id.rosdie.puzzle.domain.solver.ResumeToken
import id.rosdie.puzzle.domain.solver.SolveMode
import id.rosdie.puzzle.domain.solver.SolverProgress
import id.rosdie.puzzle.domain.solver.SolverStrategy

enum class GameStatus { READY, PLAYING, PAUSED, WON, LOST, AI_SOLVED }

enum class LossReason { OUT_OF_MOVES, OUT_OF_TIME, GHOST_WON }

@Immutable
sealed interface HintUi {
    data object None : HintUi
    data object Loading : HintUi
    data class Tile(val index: Int) : HintUi
}

@Immutable
sealed interface AiUi {
    data object Idle : AiUi

    /** Solver sedang berpikir. [progress] null sampai laporan pertama (~100 ms). */
    data class Thinking(val mode: SolveMode, val progress: SolverProgress?) : AiUi

    /** Anggaran waktu habis: tawarkan Lanjutkan, Batal, atau Solusi Cepat. */
    data class BudgetExceeded(val progress: SolverProgress, val token: ResumeToken) : AiUi

    /** Menjalankan solusi di papan. */
    data class Executing(
        val total: Int,
        val done: Int,
        val paused: Boolean,
        val optimal: Boolean,
        val strategy: SolverStrategy,
    ) : AiUi
}

@Immutable
data class WinSummary(
    val gridSize: Int,
    val moves: Int,
    val timeMs: Long,
    val stars: Int,
    val eligibleForRecord: Boolean,
    val previous: GridRecord?,
    val newMovesRecord: Boolean,
    val newTimeRecord: Boolean,
    val newAchievements: List<Achievement>,
    val isDaily: Boolean,
    /** Pemenang mode dua pemain (1 atau 2), null untuk permainan biasa. */
    val winnerPlayer: Int? = null,
    val player1Moves: Int = 0,
    val player2Moves: Int = 0,
) {
    val movesPerMinute: Double? get() = if (timeMs >= 1000) moves / (timeMs / 60_000.0) else null
    val secondsPerMove: Double? get() = if (moves > 0) timeMs / 1000.0 / moves else null
}

@Immutable
data class AiSummary(val aiMoves: Int, val playerMoves: Int, val optimal: Boolean)

enum class GameMessage { UNSOLVABLE, HINT_FAILED, IMAGE_MISSING, SAVED_GAME_MISSING, INVALID_SEED, INVALID_CHALLENGE }

@Immutable
data class GameUiState(
    val loading: Boolean = true,
    val config: GameConfig = GameConfig(4, GameMode.NUMBERS, null, ChallengeType.NORMAL, null),
    val board: PuzzleState = PuzzleState.solved(4),
    val initial: PuzzleState = PuzzleState.solved(4),
    val moves: Int = 0,
    val elapsedMs: Long = 0,
    val status: GameStatus = GameStatus.READY,
    val usedAi: Boolean = false,
    val usedHint: Boolean = false,
    val canUndo: Boolean = false,
    /** Kedalaman tumpukan urung dan papan hasil tiap urung (indeks 0 = satu urung). */
    val undoDepth: Int = 0,
    val undoBoards: List<List<Int>> = emptyList(),
    /** Mode Bertahan: bonus waktu terkumpul dan rekor baris selesai permainan ini. */
    val survivalBonusMs: Long = 0,
    val survivalBestRows: Int = 0,
    /** Latihan baris: baris target (-1 = bukan latihan) dan status selesai. */
    val drillRow: Int = -1,
    val drillDone: Boolean = false,
    /** Mode Maraton: papan berikutnya mulai otomatis, total terus bertambah. */
    val marathon: Boolean = false,
    val marathonSeed: Long = 0,
    val marathonBoards: Int = 0,
    val marathonMoves: Int = 0,
    val marathonTimeMs: Long = 0,
    /** Tantangan Mingguan: aktif dan rekor langkah minggu ini (0 = belum ada). */
    val weekly: Boolean = false,
    val weeklyBestMoves: Int = 0,
    /** Putar ulang: riwayat papan dan bingkai aktif (-1 = tidak memutar ulang). */
    val history: List<List<Int>> = emptyList(),
    val replayIndex: Int = -1,
    val replayPlaying: Boolean = false,
    /** Benchmark solver pada papan saat ini. */
    val benchmarkRunning: Boolean = false,
    val benchmarkSamples: List<BenchmarkSample> = emptyList(),
    val benchmarkFailed: Boolean = false,
    /** Balapan hantu: papan hantu per langkah (indeks 0 = papan awal). */
    val ghost: Boolean = false,
    val ghostBoards: List<List<Int>> = emptyList(),
    val hint: HintUi = HintUi.None,
    val ai: AiUi = AiUi.Idle,
    val aiSpeedMs: Int = 300,
    val showReference: Boolean = true,
    val win: WinSummary? = null,
    val lossReason: LossReason? = null,
    val aiSummary: AiSummary? = null,
    val message: GameMessage? = null,
    /** Seed acakan papan ini untuk kode seed yang bisa dibagikan. Null pada permainan pulihan. */
    val seed: Long? = null,
    /** Dua pemain bergantian: giliran dan langkah tiap pemain. */
    val passAndPlay: Boolean = false,
    val currentPlayer: Int = 1,
    val player1Moves: Int = 0,
    val player2Moves: Int = 0,
    /** Target langkah khusus dari kode tantangan. Null memakai target standar. */
    val challengeTargetMoves: Int? = null,
) {
    val size: Int get() = config.size

    val isFinished: Boolean get() = status == GameStatus.WON || status == GameStatus.LOST || status == GameStatus.AI_SOLVED

    val aiBusy: Boolean get() = ai !is AiUi.Idle

    /** Papan menerima input pemain. */
    val interactive: Boolean
        get() = !loading && !aiBusy && (status == GameStatus.READY || status == GameStatus.PLAYING)

    val remainingMoves: Int?
        get() = if (config.challenge == ChallengeType.TARGET_MOVES) {
            ((challengeTargetMoves ?: ChallengeRules.targetMoves(size)) - moves).coerceAtLeast(0)
        } else {
            null
        }

    val remainingTimeMs: Long?
        get() = when (config.challenge) {
            ChallengeType.TIME_ATTACK ->
                (ChallengeRules.timeLimitSeconds(size) * 1000 - elapsedMs).coerceAtLeast(0)
            ChallengeType.SURVIVAL ->
                SurvivalRules.remainingMs(size, survivalBonusMs, elapsedMs)
            else -> null
        }
}
