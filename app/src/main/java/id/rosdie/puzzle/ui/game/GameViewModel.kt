package id.rosdie.puzzle.ui.game

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.toRoute
import id.rosdie.puzzle.PuzzleApplication
import id.rosdie.puzzle.data.datastore.AppSettings
import id.rosdie.puzzle.data.images.BuiltInImage
import id.rosdie.puzzle.data.images.ImageRepository
import id.rosdie.puzzle.data.repository.AchievementRepository
import id.rosdie.puzzle.data.repository.GameConfig
import id.rosdie.puzzle.data.repository.GameRepository
import id.rosdie.puzzle.data.repository.SavedGame
import id.rosdie.puzzle.data.repository.TimeSource
import id.rosdie.puzzle.data.repository.UndoEntry
import id.rosdie.puzzle.domain.engine.PuzzleEngine
import id.rosdie.puzzle.domain.engine.SeedCode
import id.rosdie.puzzle.domain.model.ChallengeCode
import id.rosdie.puzzle.domain.model.ChallengeRules
import id.rosdie.puzzle.domain.model.ChallengeType
import id.rosdie.puzzle.domain.model.Difficulty
import id.rosdie.puzzle.domain.model.Direction
import id.rosdie.puzzle.domain.model.GameMode
import id.rosdie.puzzle.domain.model.GameOutcome
import id.rosdie.puzzle.domain.model.PassAndPlay
import id.rosdie.puzzle.domain.model.BenchmarkSample
import id.rosdie.puzzle.domain.model.DailyArchive
import id.rosdie.puzzle.domain.model.GhostRace
import id.rosdie.puzzle.domain.model.Marathon
import id.rosdie.puzzle.domain.model.Replay
import id.rosdie.puzzle.domain.model.RowDrills
import id.rosdie.puzzle.domain.model.SurvivalRules
import id.rosdie.puzzle.domain.model.WeeklyChallenge
import id.rosdie.puzzle.domain.model.GameResult
import id.rosdie.puzzle.domain.model.PuzzleState
import id.rosdie.puzzle.domain.model.StarRating
import id.rosdie.puzzle.domain.solver.PuzzleSolver
import id.rosdie.puzzle.domain.solver.ResumeToken
import id.rosdie.puzzle.domain.solver.SolveMode
import id.rosdie.puzzle.domain.solver.SolveRequest
import id.rosdie.puzzle.domain.solver.SolverResult
import id.rosdie.puzzle.feedback.GameFeedback
import id.rosdie.puzzle.ui.navigation.GameRoute
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.security.SecureRandom
import java.util.UUID

/**
 * ViewModel layar permainan. Sumber kebenaran untuk papan, langkah, timer, undo, hint, AI,
 * dan simpan otomatis. Undo MENAMBAH hitungan langkah (lihat README).
 */
class GameViewModel(
    private val route: GameRoute,
    private val games: GameRepository,
    private val achievements: AchievementRepository,
    private val images: ImageRepository,
    private val settings: StateFlow<AppSettings>,
    private val updateSettings: ((AppSettings) -> AppSettings) -> Unit,
    private val solver: PuzzleSolver,
    private val feedback: GameFeedback,
    private val time: TimeSource,
    private val persistScope: CoroutineScope,
    private val seeds: () -> Long = { secureRandom.nextLong() },
) : ViewModel() {

    private val _state = MutableStateFlow(
        GameUiState(showReference = settings.value.showReference, aiSpeedMs = settings.value.aiSpeedMs),
    )
    val state: StateFlow<GameUiState> = _state.asStateFlow()

    private val _boardImage = MutableStateFlow<ImageBitmap?>(null)
    val boardImage: StateFlow<ImageBitmap?> = _boardImage.asStateFlow()

    private var sessionId = UUID.randomUUID().toString()
    private val undoStack = ArrayDeque<UndoEntry>()
    private var accumulatedMs = 0L
    private var runningSinceMs: Long? = null
    private var statusBeforePause = GameStatus.READY

    private var tickerJob: Job? = null
    private var aiJob: Job? = null
    private var hintJob: Job? = null
    private var saveJob: Job? = null
    private var imageJob: Job? = null
    private val aiPaused = MutableStateFlow(false)

    init {
        viewModelScope.launch {
            when {
                route.resume -> {
                    val saved = games.loadSavedGame()
                    if (saved != null) {
                        restore(saved)
                    } else {
                        startNew(route.toConfig())
                        _state.update { it.copy(message = GameMessage.SAVED_GAME_MISSING) }
                    }
                }
                route.weekly -> startWeekly()
                route.dailyDateKey > 0 -> {
                    // Arsip harian: hasil hanya tercatat sebagai harian bila dimenangkan pada hari yang sama
                    // (aturan buildResult), jadi arsip masa lalu adalah latihan.
                    if (DailyArchive.isPlayable(route.dailyDateKey, time.todayKey())) {
                        startDaily(route.dailyDateKey)
                    } else {
                        startDaily(time.todayKey())
                    }
                }
                route.daily -> {
                    val today = time.todayKey()
                    val saved = games.loadSavedGame()
                    if (saved != null && saved.config.dailyDate == today) restore(saved) else startDaily(today)
                }
                else -> startRoute(route)
            }
        }
    }

    // ---------- Siklus permainan ----------

    private fun startWeekly() {
        val today = time.todayKey()
        val week = WeeklyChallenge.weekKey(today)
        val size = WeeklyChallenge.sizeForWeek(week)
        val seed = WeeklyChallenge.seedForWeek(week)
        val config = GameConfig(size, GameMode.NUMBERS, null, ChallengeType.NORMAL, null)
        val best = if (WeeklyChallenge.isCurrentWeek(settings.value.weeklyBestWeek, today)) {
            settings.value.weeklyBestMoves
        } else {
            0
        }
        startNew(config, PuzzleEngine.shuffle(size, seed), seed = seed, weekly = true, weeklyBestMoves = best)
    }

    private fun startDaily(dateKey: Int) {
        val config = GameConfig(PuzzleEngine.DAILY_SIZE, GameMode.NUMBERS, null, ChallengeType.NORMAL, dateKey)
        startNew(config, PuzzleEngine.dailyPuzzle(dateKey), seed = PuzzleEngine.dailySeed(dateKey))
    }

    /** Mulai permainan dari rute: kode seed valid menghasilkan acakan yang sama persis. */
    fun startRoute(route: GameRoute) {
        abandonIfNeeded()
        val config = route.toConfig()
        if (route.drillRow in RowDrills.drillRows(config.size)) {
            startDrill(config, route.drillRow)
            return
        }
        val challengeText = route.challengeCode?.trim().orEmpty()
        if (challengeText.isNotEmpty()) {
            val data = ChallengeCode.decode(challengeText)
            if (data == null) {
                startNew(config, passAndPlay = route.passAndPlay, ghost = route.ghost)
                _state.update { it.copy(message = GameMessage.INVALID_CHALLENGE) }
            } else {
                val challengeConfig = config.copy(size = data.size, challenge = ChallengeType.TARGET_MOVES, dailyDate = null)
                startNew(
                    challengeConfig,
                    board = PuzzleState.of(data.size, data.tiles),
                    passAndPlay = route.passAndPlay,
                    challengeTargetMoves = data.targetMoves,
                    ghost = route.ghost,
                )
            }
            return
        }
        val seedText = route.seedCode?.trim().orEmpty()
        if (seedText.isEmpty()) {
            if (route.marathon) {
                val baseSeed = seeds()
                startNew(config, seed = baseSeed, passAndPlay = route.passAndPlay, marathon = true, marathonSeed = baseSeed, ghost = route.ghost)
            } else {
                startNew(config, passAndPlay = route.passAndPlay, ghost = route.ghost)
            }
            return
        }
        val seed = SeedCode.parse(seedText)
        if (seed == null) {
            startNew(config, passAndPlay = route.passAndPlay, ghost = route.ghost)
            _state.update { it.copy(message = GameMessage.INVALID_SEED) }
        } else {
            startNew(config, seed = seed, passAndPlay = route.passAndPlay, marathon = route.marathon, marathonSeed = seed, ghost = route.ghost)
        }
    }

    private fun startNew(
        requested: GameConfig,
        board: PuzzleState? = null,
        seed: Long? = null,
        passAndPlay: Boolean = false,
        challengeTargetMoves: Int? = null,
        drillRow: Int = -1,
        marathon: Boolean = false,
        marathonSeed: Long = 0,
        marathonBoards: Int = 0,
        marathonMoves: Int = 0,
        marathonTimeMs: Long = 0,
        weekly: Boolean = false,
        weeklyBestMoves: Int = 0,
        ghost: Boolean = false,
    ) {
        cancelBackgroundWork()
        val config = if (requested.mode == GameMode.IMAGE && requested.imageId == null) {
            requested.copy(imageId = BuiltInImage.SUNSET.imageId)
        } else {
            requested
        }
        sessionId = UUID.randomUUID().toString()
        val usedSeed = seed ?: seeds()
        val start = board ?: PuzzleEngine.shuffle(config.size, usedSeed)
        undoStack.clear()
        accumulatedMs = 0
        runningSinceMs = null
        _state.update {
            it.copy(
                loading = false,
                config = config,
                board = start,
                initial = start,
                moves = 0,
                elapsedMs = 0,
                status = GameStatus.READY,
                usedAi = false,
                usedHint = false,
                canUndo = false,
                hint = HintUi.None,
                ai = AiUi.Idle,
                win = null,
                lossReason = null,
                aiSummary = null,
                seed = if (board != null) seed else usedSeed,
                passAndPlay = passAndPlay,
                currentPlayer = PassAndPlay.PLAYER_ONE,
                player1Moves = 0,
                player2Moves = 0,
                challengeTargetMoves = challengeTargetMoves,
                survivalBonusMs = 0,
                survivalBestRows = 0,
                drillRow = drillRow,
                drillDone = false,
                marathon = marathon,
                marathonSeed = marathonSeed,
                marathonBoards = marathonBoards,
                marathonMoves = marathonMoves,
                marathonTimeMs = marathonTimeMs,
                weekly = weekly,
                weeklyBestMoves = weeklyBestMoves,
                ghost = ghost,
                ghostBoards = emptyList(),
                history = listOf(start.toList()),
                replayIndex = -1,
                replayPlaying = false,
                undoDepth = 0,
                undoBoards = emptyList(),
            )
        }
        loadImage(config)
        if (ghost) prepareGhost(start)
    }

    /** Solver menyiapkan papan hantu untuk balapan; kegagalan solver mematikan hantu. */
    private fun prepareGhost(start: PuzzleState) {
        viewModelScope.launch {
            val result = solver.solve(
                start,
                SolveRequest(mode = SolveMode.QUICK, timeBudgetMs = 20_000, resume = null, onProgress = {}),
            )
            if (result is SolverResult.Solved) {
                val boards = ArrayList<List<Int>>()
                var current = start
                boards += current.toList()
                for (dir in result.moves) {
                    current = PuzzleEngine.move(current, dir) ?: break
                    boards += current.toList()
                }
                _state.update { if (it.ghost) it.copy(ghostBoards = boards) else it }
            } else {
                _state.update { it.copy(ghost = false) }
            }
        }
    }

    private fun restore(saved: SavedGame) {
        cancelBackgroundWork()
        sessionId = saved.sessionId
        undoStack.clear()
        saved.undo.takeLast(MAX_UNDO).forEach { undoStack.addLast(it) }
        accumulatedMs = saved.elapsedMs
        runningSinceMs = null
        val status = when {
            saved.moves == 0 -> GameStatus.READY
            saved.paused -> GameStatus.PAUSED
            else -> GameStatus.PLAYING
        }
        statusBeforePause = if (saved.moves > 0) GameStatus.PLAYING else GameStatus.READY
        _state.update {
            it.copy(
                loading = false,
                config = saved.config,
                board = saved.board,
                initial = saved.initial,
                moves = saved.moves,
                elapsedMs = saved.elapsedMs,
                status = status,
                usedAi = saved.usedAi,
                usedHint = saved.usedHint,
                canUndo = undoStack.isNotEmpty(),
                hint = HintUi.None,
                ai = AiUi.Idle,
                win = null,
                lossReason = null,
                aiSummary = null,
                seed = null,
                passAndPlay = false,
                currentPlayer = PassAndPlay.PLAYER_ONE,
                player1Moves = 0,
                player2Moves = 0,
                challengeTargetMoves = null,
                // Bonus Bertahan tidak disimpan di SavedGame; pulihkan mulai dari anggaran dasar.
                survivalBonusMs = 0,
                survivalBestRows = 0,
                drillRow = -1,
                drillDone = false,
                marathon = false,
                marathonSeed = 0,
                marathonBoards = 0,
                marathonMoves = 0,
                marathonTimeMs = 0,
                weekly = false,
                weeklyBestMoves = 0,
                ghost = false,
                ghostBoards = emptyList(),
                history = listOf(saved.board.toList()),
                replayIndex = -1,
                replayPlaying = false,
                undoDepth = undoStack.size,
                undoBoards = undoBoards(),
            )
        }
        if (status == GameStatus.PLAYING) startClock()
        loadImage(saved.config)
    }

    private fun loadImage(config: GameConfig) {
        imageJob?.cancel()
        if (config.mode != GameMode.IMAGE) {
            _boardImage.value = null
            return
        }
        val id = config.imageId ?: return
        imageJob = viewModelScope.launch {
            val bmp = images.loadBoardBitmap(id)
            if (bmp == null) {
                _boardImage.value = null
                _state.update {
                    it.copy(config = it.config.copy(mode = GameMode.NUMBERS, imageId = null), message = GameMessage.IMAGE_MISSING)
                }
            } else {
                _boardImage.value = bmp.asImageBitmap()
            }
        }
    }

    // ---------- Input pemain ----------

    /** Ketuk: tile sebaris/sekolom dengan kotak kosong menggeser seluruh barisan. */
    fun onTileTap(index: Int) {
        val s = _state.value
        if (!s.interactive) return
        val moves = PuzzleEngine.lineMoves(s.board, index)
        if (moves.isEmpty()) feedback.invalid() else applyPlayerMoves(moves)
    }

    /** Swipe di papan: tile di sisi berlawanan dari arah swipe masuk ke kotak kosong. */
    fun onSwipe(direction: Direction) {
        val s = _state.value
        if (!s.interactive) return
        if (PuzzleEngine.canMove(s.board, direction)) applyPlayerMoves(listOf(direction)) else feedback.invalid()
    }

    /** Seret: tile dilepas di kotak kosong. */
    fun onDragCommit(index: Int) {
        val s = _state.value
        if (!s.interactive) return
        val d = PuzzleEngine.directionForTile(s.board, index)
        if (d == null) feedback.invalid() else applyPlayerMoves(listOf(d))
    }

    fun onInvalidGesture() {
        if (_state.value.interactive) feedback.invalid()
    }

    private fun applyPlayerMoves(dirs: List<Direction>) {
        val before = _state.value.board
        val after = PuzzleEngine.applyAll(before, dirs)
        undoStack.addLast(UndoEntry(before.toList(), dirs.size))
        while (undoStack.size > MAX_UNDO) undoStack.removeFirst()
        hintJob?.cancel()
        _state.update {
            it.copy(
                board = after,
                history = (it.history + listOf(after.toList())).takeLast(MAX_HISTORY),
                moves = it.moves + dirs.size,
                status = GameStatus.PLAYING,
                canUndo = true,
                undoDepth = undoStack.size,
                undoBoards = undoBoards(),
                hint = HintUi.None,
                player1Moves = if (it.passAndPlay && it.currentPlayer == PassAndPlay.PLAYER_ONE) it.player1Moves + dirs.size else it.player1Moves,
                player2Moves = if (it.passAndPlay && it.currentPlayer == PassAndPlay.PLAYER_TWO) it.player2Moves + dirs.size else it.player2Moves,
                // Giliran berganti setelah aksi; gerakan penyelesaian tidak mengganti giliran,
                // jadi currentPlayer tetap pemenang.
                currentPlayer = if (it.passAndPlay && !after.isSolved) PassAndPlay.nextPlayer(it.currentPlayer) else it.currentPlayer,
            )
        }
        startClock()
        feedback.moveProgress(after.correctCount, after.cellCount - 1)
        afterMove()
    }

    /** Undo: kembalikan papan sebelum aksi terakhir. Hitungan langkah tetap BERTAMBAH. */
    fun undo() {
        val s = _state.value
        if (!s.interactive || undoStack.isEmpty()) return
        val entry = undoStack.removeLast()
        hintJob?.cancel()
        _state.update {
            it.copy(
                board = PuzzleState.of(it.size, entry.tiles),
                history = (it.history + listOf(entry.tiles)).takeLast(MAX_HISTORY),
                moves = it.moves + entry.count,
                canUndo = undoStack.isNotEmpty(),
                hint = HintUi.None,
                // Undo tidak mengganti giliran; langkah undo dibebankan ke pemain yang menekan undo.
                player1Moves = if (it.passAndPlay && it.currentPlayer == PassAndPlay.PLAYER_ONE) it.player1Moves + entry.count else it.player1Moves,
                player2Moves = if (it.passAndPlay && it.currentPlayer == PassAndPlay.PLAYER_TWO) it.player2Moves + entry.count else it.player2Moves,
                undoDepth = undoStack.size,
                undoBoards = undoBoards(),
            )
        }
        feedback.move()
        afterMove()
    }

    /** Papan hasil tiap urung: indeks 0 = papan setelah satu urung. */
    private fun undoBoards(): List<List<Int>> = undoStack.reversed().map { it.tiles }

    /** Urung beberapa langkah sekaligus dari linimasa. Hitungan langkah tetap bertambah. */
    fun undoTo(stepsBack: Int) {
        repeat(stepsBack.coerceIn(0, undoStack.size)) { undo() }
    }

    // ---------- Putar ulang ----------

    fun setReplayIndex(index: Int) {
        _state.update { it.copy(replayIndex = Replay.clampIndex(index, it.history.size), replayPlaying = false) }
    }

    fun replayStep(delta: Int) {
        _state.update {
            val next = Replay.step(if (it.replayIndex < 0) it.history.size - 1 else it.replayIndex, delta, it.history.size)
            it.copy(replayIndex = next, replayPlaying = it.replayPlaying && !Replay.isAtEnd(next, it.history.size))
        }
    }

    fun setReplayPlaying(playing: Boolean) {
        _state.update {
            val start = if (playing && Replay.isAtEnd(it.replayIndex, it.history.size)) 0 else it.replayIndex
            it.copy(replayIndex = if (it.replayIndex < 0) 0 else start, replayPlaying = playing)
        }
    }

    fun exitReplay() {
        _state.update { it.copy(replayIndex = -1, replayPlaying = false) }
    }

    /** Mulai latihan baris: baris di atas target sudah selesai. Latihan tidak mencatat hasil. */
    fun startDrill(config: GameConfig, row: Int) {
        val seed = seeds()
        startNew(
            config.copy(challenge = ChallengeType.NORMAL, dailyDate = null),
            board = PuzzleState.of(config.size, RowDrills.generate(config.size, row, seed)),
            seed = seed,
            drillRow = row,
        )
    }

    fun nextDrill() {
        val s = _state.value
        RowDrills.nextRow(s.drillRow, s.size)?.let { startDrill(s.config, it) }
    }

    fun replayDrill() {
        val s = _state.value
        if (s.drillRow >= 0) startDrill(s.config, s.drillRow)
    }

    private fun completeDrill() {
        stopClock()
        hintJob?.cancel()
        _state.update { it.copy(drillDone = true, hint = HintUi.None) }
        feedback.win()
    }

    private fun afterMove() {
        creditSurvivalRows()
        val s = _state.value
        when {
            s.board.isSolved -> if (s.drillRow >= 0) completeDrill() else onPlayerWin()
            s.drillRow >= 0 && !s.drillDone &&
                RowDrills.isRowComplete(s.board.toList(), s.size, s.drillRow) -> completeDrill()
            s.config.challenge == ChallengeType.TARGET_MOVES &&
                s.moves >= (s.challengeTargetMoves ?: ChallengeRules.targetMoves(s.size)) ->
                onLose(LossReason.OUT_OF_MOVES)
            else -> scheduleSave()
        }
    }

    /** Mode Bertahan: beri bonus waktu saat jumlah baris selesai melewati rekor permainan ini. */
    private fun creditSurvivalRows() {
        val s = _state.value
        if (s.config.challenge != ChallengeType.SURVIVAL || s.board.isSolved) return
        val rows = s.board.completedRows().size
        if (rows <= s.survivalBestRows) return
        val bonus = SurvivalRules.bonusSeconds(s.size, s.survivalBestRows, rows) * 1000
        _state.update {
            it.copy(
                survivalBestRows = rows,
                survivalBonusMs = it.survivalBonusMs + bonus,
            )
        }
    }

    // ---------- Kontrol ----------

    /** Reset = puzzle yang sama kembali ke posisi awal acakan. */
    fun reset() {
        cancelBackgroundWork()
        undoStack.clear()
        accumulatedMs = 0
        runningSinceMs = null
        _state.update {
            it.copy(
                board = it.initial,
                history = listOf(it.initial.toList()),
                replayIndex = -1,
                replayPlaying = false,
                drillDone = false,
                moves = 0,
                elapsedMs = 0,
                status = GameStatus.READY,
                canUndo = false,
                undoDepth = 0,
                undoBoards = emptyList(),
                hint = HintUi.None,
                ai = AiUi.Idle,
                win = null,
                lossReason = null,
                aiSummary = null,
                currentPlayer = PassAndPlay.PLAYER_ONE,
                player1Moves = 0,
                player2Moves = 0,
            )
        }
        persistScope.launch { games.clearSavedGame(sessionId) }
    }

    /** Acak = puzzle baru dengan konfigurasi yang sama. */
    fun shuffle() {
        val s = _state.value
        if (s.config.isDaily) return
        abandonIfNeeded()
        startNew(s.config, passAndPlay = s.passAndPlay, ghost = s.ghost)
    }

    /** Mengganti kesulitan langsung membuat puzzle baru. */
    fun changeDifficulty(size: Int) {
        val s = _state.value
        if (s.config.isDaily || s.size == size) return
        abandonIfNeeded()
        startNew(s.config.copy(size = size), passAndPlay = s.passAndPlay, ghost = s.ghost)
        updateSettings { it.copy(difficulty = Difficulty.fromSize(size)) }
    }

    fun newGame(config: GameConfig) {
        abandonIfNeeded()
        startNew(config.copy(dailyDate = null), passAndPlay = _state.value.passAndPlay)
    }

    fun togglePause() {
        when (_state.value.status) {
            GameStatus.PLAYING, GameStatus.READY -> pause()
            GameStatus.PAUSED -> resume()
            else -> Unit
        }
    }

    fun pause() {
        val s = _state.value
        if (s.loading || s.aiBusy) return
        if (s.status != GameStatus.PLAYING && s.status != GameStatus.READY) return
        statusBeforePause = s.status
        stopClock()
        hintJob?.cancel()
        _state.update { it.copy(status = GameStatus.PAUSED, hint = if (it.hint is HintUi.Loading) HintUi.None else it.hint) }
        saveNow()
    }

    fun resume() {
        if (_state.value.status != GameStatus.PAUSED) return
        val next = if (_state.value.moves > 0) GameStatus.PLAYING else statusBeforePause
        _state.update { it.copy(status = next) }
        if (next == GameStatus.PLAYING) startClock()
    }

    fun toggleReference() = _state.update { it.copy(showReference = !it.showReference) }

    fun setAiSpeed(ms: Int) {
        val v = ms.coerceIn(AppSettings.MIN_AI_SPEED_MS, AppSettings.MAX_AI_SPEED_MS)
        _state.update { it.copy(aiSpeedMs = v) }
        updateSettings { it.copy(aiSpeedMs = v) }
    }

    fun dismissMessage() = _state.update { it.copy(message = null) }

    /** Dipanggil saat aplikasi ke latar belakang (ON_STOP): jeda dan simpan. */
    fun onAppBackgrounded() {
        if (_state.value.status == GameStatus.PLAYING && !_state.value.aiBusy) pause() else saveNow()
    }

    // ---------- Hint ----------

    fun requestHint() {
        val s = _state.value
        if (!s.interactive || s.hint is HintUi.Loading) return
        hintJob?.cancel()
        val board = s.board
        _state.update { it.copy(hint = HintUi.Loading) }
        hintJob = viewModelScope.launch {
            val dir = solver.hint(board)
            if (_state.value.board != board) return@launch
            if (dir == null) {
                _state.update { it.copy(hint = HintUi.None, message = GameMessage.HINT_FAILED) }
            } else {
                val idx = PuzzleEngine.tileIndexFor(board, dir)
                _state.update { it.copy(hint = HintUi.Tile(idx), usedHint = true) }
                scheduleSave()
            }
        }
    }

    // ---------- AI solver ----------

    private var benchmarkJob: Job? = null

    /** Ukur solver cepat tiga kali pada papan saat ini; papan tidak berubah. */
    fun runBenchmark() {
        val s = _state.value
        if (s.benchmarkRunning || s.loading || s.ai !is AiUi.Idle) return
        val board = s.board
        _state.update { it.copy(benchmarkRunning = true, benchmarkSamples = emptyList(), benchmarkFailed = false) }
        benchmarkJob = viewModelScope.launch {
            val samples = ArrayList<BenchmarkSample>()
            var failed = false
            repeat(BENCHMARK_RUNS) {
                val started = time.elapsedMs()
                val result = solver.solve(
                    board,
                    SolveRequest(mode = SolveMode.QUICK, timeBudgetMs = 15_000, resume = null, onProgress = {}),
                )
                val elapsed = time.elapsedMs() - started
                when (result) {
                    is SolverResult.Solved -> samples += BenchmarkSample(
                        timeMs = elapsed,
                        iterations = result.stats.iterations,
                        moves = result.moves.size,
                        optimal = result.optimal,
                    )
                    else -> failed = true
                }
                _state.update {
                    it.copy(benchmarkSamples = samples.toList(), benchmarkFailed = failed, benchmarkRunning = !failed)
                }
                if (failed) return@launch
            }
            _state.update { it.copy(benchmarkRunning = false) }
        }
    }

    fun cancelBenchmark() {
        benchmarkJob?.cancel()
        benchmarkJob = null
        _state.update { it.copy(benchmarkRunning = false) }
    }

    fun solveWithAi() = startSolver(SolveMode.BEST, null)

    fun quickSolve() = startSolver(SolveMode.QUICK, null)

    fun continueAi() {
        val ai = _state.value.ai as? AiUi.BudgetExceeded ?: return
        startSolver(SolveMode.BEST, ai.token)
    }

    private fun startSolver(mode: SolveMode, resume: ResumeToken?) {
        val s = _state.value
        val canStart = !s.loading && (s.status == GameStatus.READY || s.status == GameStatus.PLAYING) &&
            (s.ai is AiUi.Idle || s.ai is AiUi.BudgetExceeded)
        if (!canStart) return
        hintJob?.cancel()
        aiJob?.cancel()
        stopClock()
        val board = s.board
        _state.update { it.copy(ai = AiUi.Thinking(mode, null), hint = HintUi.None) }
        aiJob = viewModelScope.launch {
            val request = SolveRequest(
                mode = mode,
                timeBudgetMs = if (resume != null) null else PuzzleSolver.DEFAULT_TIME_BUDGET_MS,
                resume = resume,
                onProgress = { p ->
                    _state.update { st -> if (st.ai is AiUi.Thinking) st.copy(ai = AiUi.Thinking(mode, p)) else st }
                },
            )
            when (val result = solver.solve(board, request)) {
                is SolverResult.Solved -> execute(result)
                is SolverResult.BudgetExceeded ->
                    _state.update { it.copy(ai = AiUi.BudgetExceeded(result.stats, result.resume)) }
                SolverResult.Unsolvable -> {
                    _state.update { it.copy(ai = AiUi.Idle, message = GameMessage.UNSOLVABLE) }
                    resumeClockIfPlaying()
                }
            }
        }
    }

    /** Batal: coroutine solver benar-benar dibatalkan; papan tetap seperti sebelum solver jalan. */
    fun cancelAi() {
        val ai = _state.value.ai
        if (ai !is AiUi.Thinking && ai !is AiUi.BudgetExceeded) return
        aiJob?.cancel()
        aiJob = null
        _state.update { it.copy(ai = AiUi.Idle) }
        resumeClockIfPlaying()
    }

    fun toggleAiExecutionPause() {
        val ai = _state.value.ai as? AiUi.Executing ?: return
        val paused = !ai.paused
        aiPaused.value = paused
        _state.update { it.copy(ai = ai.copy(paused = paused)) }
    }

    /** Hentikan eksekusi AI; pemain melanjutkan dari posisi sekarang (tetap ditandai memakai AI). */
    fun stopAiExecution() {
        if (_state.value.ai !is AiUi.Executing) return
        aiJob?.cancel()
        aiJob = null
        aiPaused.value = false
        _state.update {
            it.copy(ai = AiUi.Idle, status = if (it.moves > 0) GameStatus.PLAYING else GameStatus.READY)
        }
        resumeClockIfPlaying()
        scheduleSave()
    }

    private suspend fun execute(result: SolverResult.Solved) {
        undoStack.clear()
        aiPaused.value = false
        _state.update {
            it.copy(
                usedAi = true,
                canUndo = false,
                undoDepth = 0,
                undoBoards = emptyList(),
                ai = AiUi.Executing(result.moves.size, 0, false, result.optimal, result.strategy),
            )
        }
        for ((i, d) in result.moves.withIndex()) {
            aiPaused.first { !it }
            val next = PuzzleEngine.move(_state.value.board, d) ?: break
            _state.update { st ->
                st.copy(
                    board = next,
                    history = (st.history + listOf(next.toList())).takeLast(MAX_HISTORY),
                    ai = (st.ai as? AiUi.Executing)?.copy(done = i + 1) ?: st.ai,
                )
            }
            feedback.aiStep()
            delay(_state.value.aiSpeedMs.toLong())
        }
        if (_state.value.board.isSolved) onAiSolved(result) else stopAiExecution()
    }

    private fun onAiSolved(result: SolverResult.Solved) {
        val s = _state.value
        stopClock()
        _state.update {
            it.copy(
                status = GameStatus.AI_SOLVED,
                ai = AiUi.Idle,
                aiSummary = AiSummary(result.moves.size, s.moves, result.optimal),
            )
        }
        val record = buildResult(GameOutcome.AI_SOLVED)
        val session = sessionId
        persistScope.launch {
            games.recordResult(record)
            games.clearSavedGame(session)
        }
    }

    // ---------- Akhir permainan ----------

    private fun onPlayerWin() {
        stopClock()
        hintJob?.cancel()
        val s = _state.value
        val result = buildResult(GameOutcome.WON)
        if (s.weekly) {
            val today = time.todayKey()
            val week = WeeklyChallenge.weekKey(today)
            updateSettings { cur ->
                val best = if (cur.weeklyBestWeek == week) cur.weeklyBestMoves else 0
                cur.copy(weeklyBestWeek = week, weeklyBestMoves = WeeklyChallenge.improvedBest(best, result.moves))
            }
        }
        if (s.marathon) {
            // Maraton: catat hasil papan ini, lalu papan berikutnya mulai otomatis.
            val totals = Marathon.addBoard(
                Marathon.Totals(s.marathonBoards, s.marathonMoves, s.marathonTimeMs),
                result.moves,
                s.elapsedMs,
            )
            val session = sessionId
            persistScope.launch {
                games.recordResult(result)
                games.clearSavedGame(session)
                achievements.evaluate(games.getAllResults(), images.customCount())
            }
            feedback.win()
            startNew(
                s.config,
                seed = Marathon.seedForBoard(s.marathonSeed, totals.boards),
                passAndPlay = s.passAndPlay,
                marathon = true,
                marathonSeed = s.marathonSeed,
                marathonBoards = totals.boards,
                marathonMoves = totals.moves,
                marathonTimeMs = totals.timeMs,
                ghost = s.ghost,
            )
            return
        }
        _state.update { it.copy(status = GameStatus.WON) }
        feedback.win()
        val session = sessionId
        persistScope.launch {
            val comparison = games.recordResult(result)
            games.clearSavedGame(session)
            val unlocked = achievements.evaluate(games.getAllResults(), images.customCount())
            _state.update {
                if (it.status != GameStatus.WON) {
                    it
                } else {
                    it.copy(
                        win = WinSummary(
                            gridSize = s.size,
                            moves = result.moves,
                            timeMs = s.elapsedMs,
                            stars = result.stars,
                            eligibleForRecord = comparison.eligible,
                            previous = comparison.previous,
                            newMovesRecord = comparison.newMovesRecord,
                            newTimeRecord = comparison.newTimeRecord,
                            newAchievements = unlocked,
                            isDaily = result.dailyDate != null,
                            winnerPlayer = if (s.passAndPlay) s.currentPlayer else null,
                            player1Moves = s.player1Moves,
                            player2Moves = s.player2Moves,
                        ),
                    )
                }
            }
        }
    }

    private fun onLose(reason: LossReason) {
        stopClock()
        hintJob?.cancel()
        _state.update { it.copy(status = GameStatus.LOST, lossReason = reason, hint = HintUi.None) }
        feedback.lose()
        val result = buildResult(GameOutcome.LOST)
        val session = sessionId
        persistScope.launch {
            games.recordResult(result)
            games.clearSavedGame(session)
        }
    }

    private fun buildResult(outcome: GameOutcome): GameResult {
        val s = _state.value
        val elapsed = currentElapsed()
        val today = time.todayKey()
        return GameResult(
            gridSize = s.size,
            mode = s.config.mode,
            moves = s.moves,
            timeSeconds = elapsed / 1000,
            usedAi = s.usedAi,
            usedHint = s.usedHint,
            stars = if (outcome == GameOutcome.WON) StarRating.stars(s.size, s.moves) else 0,
            challengeType = s.config.challenge,
            // Puzzle Harian hanya dihitung bila diselesaikan pada hari yang sama.
            dailyDate = s.config.dailyDate?.takeIf { it == today && outcome == GameOutcome.WON },
            outcome = outcome,
            playedAt = time.nowMs(),
            imageId = s.config.imageId.takeIf { s.config.mode == GameMode.IMAGE },
        )
    }

    private fun abandonIfNeeded() {
        val s = _state.value
        if (s.moves == 0 || s.isFinished) return
        val result = buildResult(GameOutcome.ABANDONED)
        val session = sessionId
        persistScope.launch {
            games.recordResult(result)
            games.clearSavedGame(session)
        }
    }

    // ---------- Timer ----------

    private fun currentElapsed(): Long = accumulatedMs + (runningSinceMs?.let { time.elapsedMs() - it } ?: 0L)

    private fun startClock() {
        if (runningSinceMs != null) return
        runningSinceMs = time.elapsedMs()
        tickerJob?.cancel()
        tickerJob = viewModelScope.launch {
            while (isActive) {
                delay(TICK_MS)
                val elapsed = currentElapsed()
                _state.update { it.copy(elapsedMs = elapsed) }
                val s = _state.value
                val timeBudgetMs = when (s.config.challenge) {
                    ChallengeType.TIME_ATTACK -> ChallengeRules.timeLimitSeconds(s.size) * 1000
                    ChallengeType.SURVIVAL -> SurvivalRules.budgetMs(s.size, s.survivalBonusMs)
                    else -> null
                }
                if (timeBudgetMs != null && s.status == GameStatus.PLAYING && elapsed >= timeBudgetMs) {
                    _state.update { it.copy(elapsedMs = timeBudgetMs) }
                    onLose(LossReason.OUT_OF_TIME)
                }
                if (s.ghost && s.status == GameStatus.PLAYING && s.ghostBoards.size > 1 &&
                    GhostRace.ghostFinished(elapsed, s.ghostBoards.size - 1, GhostRace.intervalMs(s.size))
                ) {
                    onLose(LossReason.GHOST_WON)
                }
            }
        }
    }

    private fun stopClock() {
        runningSinceMs?.let { accumulatedMs += time.elapsedMs() - it }
        runningSinceMs = null
        tickerJob?.cancel()
        tickerJob = null
        _state.update { it.copy(elapsedMs = accumulatedMs) }
    }

    private fun resumeClockIfPlaying() {
        if (_state.value.status == GameStatus.PLAYING) startClock()
    }

    // ---------- Simpan otomatis ----------

    private fun scheduleSave() {
        // Latihan baris tidak disimpan sebagai permainan lanjutkan.
        if (_state.value.drillRow >= 0) return
        saveJob?.cancel()
        saveJob = viewModelScope.launch {
            delay(SAVE_DEBOUNCE_MS)
            saveNow()
        }
    }

    fun saveNow(forcePaused: Boolean = false) {
        saveJob?.cancel()
        val s = _state.value
        if (s.loading || s.isFinished || s.moves == 0) return
        val snapshot = SavedGame(
            sessionId = sessionId,
            config = s.config,
            board = s.board,
            initial = s.initial,
            moves = s.moves,
            elapsedMs = currentElapsed(),
            undo = undoStack.toList(),
            paused = forcePaused || s.status == GameStatus.PAUSED,
            usedAi = s.usedAi,
            usedHint = s.usedHint,
            savedAt = time.nowMs(),
        )
        persistScope.launch { withContext(NonCancellable) { games.saveGame(snapshot) } }
    }

    private fun cancelBackgroundWork() {
        aiJob?.cancel(); aiJob = null
        hintJob?.cancel(); hintJob = null
        tickerJob?.cancel(); tickerJob = null
        saveJob?.cancel(); saveJob = null
        aiPaused.value = false
    }

    override fun onCleared() {
        // Meninggalkan layar = permainan dijeda dan disimpan.
        saveNow(forcePaused = true)
    }

    companion object {
        const val MAX_UNDO = 50
        const val MAX_HISTORY = 1000
        const val BENCHMARK_RUNS = 3
        private const val TICK_MS = 200L
        private const val SAVE_DEBOUNCE_MS = 1_000L
        private val secureRandom = SecureRandom()

        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PuzzleApplication
                val c = app.container
                val handle: SavedStateHandle = createSavedStateHandle()
                GameViewModel(
                    route = handle.toRoute<GameRoute>(),
                    games = c.games,
                    achievements = c.achievements,
                    images = c.images,
                    settings = c.settings,
                    updateSettings = c::updateSettings,
                    solver = c.solver,
                    feedback = c.feedback,
                    time = c.time,
                    persistScope = c.appScope,
                )
            }
        }
    }
}
