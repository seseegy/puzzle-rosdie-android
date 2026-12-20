package id.rosdie.puzzle.ui.home

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.graphics.Color
import id.rosdie.puzzle.ui.components.AppCard
import id.rosdie.puzzle.ui.components.Label
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import id.rosdie.puzzle.AppContainer
import id.rosdie.puzzle.R
import id.rosdie.puzzle.data.images.BuiltInImage
import id.rosdie.puzzle.data.images.ImageIds
import id.rosdie.puzzle.data.repository.GameConfig
import id.rosdie.puzzle.domain.model.ChallengeRules
import id.rosdie.puzzle.domain.model.RowDrills
import id.rosdie.puzzle.domain.model.SurvivalRules
import id.rosdie.puzzle.domain.model.ChallengeType
import id.rosdie.puzzle.domain.model.Difficulty
import id.rosdie.puzzle.domain.engine.SeedCode
import id.rosdie.puzzle.domain.model.ChallengeCode
import id.rosdie.puzzle.domain.model.GameMode
import id.rosdie.puzzle.ui.components.AppIcons
import id.rosdie.puzzle.ui.navigation.GameRoute
import id.rosdie.puzzle.ui.components.BuiltInThumb
import id.rosdie.puzzle.ui.components.PrimaryButton
import id.rosdie.puzzle.ui.components.SegmentedSelector
import id.rosdie.puzzle.ui.components.CustomThumb
import id.rosdie.puzzle.ui.components.formatSecondsClock
import id.rosdie.puzzle.ui.gallery.rememberImageImport

@Composable
fun difficultyLabel(size: Int): String = stringResource(
    when (size) {
        2 -> R.string.difficulty_kids
        3 -> R.string.difficulty_easy
        4 -> R.string.difficulty_normal
        5 -> R.string.difficulty_hard
        else -> R.string.difficulty_expert
    },
)

/** Pilih mode, gambar, kesulitan, dan jenis permainan sebelum mulai. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameSetupSheet(
    container: AppContainer,
    initial: GameConfig,
    onStart: (GameRoute) -> Unit,
    onDismiss: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var mode by remember { mutableStateOf(initial.mode) }
    var imageId by remember { mutableStateOf(initial.imageId ?: BuiltInImage.SUNSET.imageId) }
    var size by remember { mutableIntStateOf(initial.size) }
    var challenge by remember { mutableStateOf(initial.challenge) }
    var seedText by remember { mutableStateOf("") }
    var passAndPlay by remember { mutableStateOf(false) }
    var marathon by remember { mutableStateOf(false) }
    var ghost by remember { mutableStateOf(false) }
    var drillEnabled by remember { mutableStateOf(false) }
    var drillRow by remember { mutableIntStateOf(0) }
    var challengeText by remember { mutableStateOf("") }
    val seedValid = seedText.isBlank() || SeedCode.isValid(seedText)
    val challengeValid = challengeText.isBlank() || ChallengeCode.isValid(challengeText)
    val custom by container.images.customImages.collectAsStateWithLifecycle(emptyList())
    val importer = rememberImageImport(container) { img ->
        imageId = ImageIds.custom(img.id)
        mode = GameMode.IMAGE
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
        scrimColor = Color.Black.copy(alpha = 0.6f),
    ) {
        Column(
            Modifier
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .navigationBarsPadding(),
        ) {
            Text(stringResource(R.string.setup_title), style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(16.dp))

            Label(stringResource(R.string.setup_mode))
            SegmentedSelector(
                options = GameMode.entries.toList(),
                selected = mode,
                onSelect = { mode = it },
                label = { stringResource(if (it == GameMode.NUMBERS) R.string.mode_numbers else R.string.mode_image) },
            )
            if (mode == GameMode.IMAGE) {
                Spacer(Modifier.height(12.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(BuiltInImage.entries, key = { it.key }) { img ->
                        val title = stringResource(img.titleRes)
                        ThumbChoice(selected = imageId == img.imageId, label = title, onClick = { imageId = img.imageId }) {
                            BuiltInThumb(img, container.images, null, Modifier.size(76.dp))
                        }
                    }
                    items(custom, key = { it.id }) { img ->
                        val id = ImageIds.custom(img.id)
                        ThumbChoice(selected = imageId == id, label = stringResource(R.string.image_custom), onClick = { imageId = id }) {
                            CustomThumb(img, null, Modifier.size(76.dp))
                        }
                    }
                    item {
                        AddChoice(AppIcons.AddPhoto, stringResource(R.string.gallery_add_gallery), importer.pickFromGallery)
                    }
                    item {
                        AddChoice(AppIcons.Camera, stringResource(R.string.gallery_add_camera), importer.takePhoto)
                    }
                }
            }

            Spacer(Modifier.height(20.dp))
            Label(stringResource(R.string.setup_difficulty))
            SegmentedSelector(
                options = Difficulty.entries.map { it.size },
                selected = size,
                onSelect = { size = it },
                label = { difficultyLabel(it) },
                sublabel = { stringResource(R.string.grid_label, it, it) },
            )

            Spacer(Modifier.height(20.dp))
            Label(stringResource(R.string.setup_challenge))
            Column(Modifier.selectableGroup()) {
                ChallengeType.entries.forEach { c ->
                    val desc = when (c) {
                        ChallengeType.NORMAL -> stringResource(R.string.challenge_normal_desc)
                        ChallengeType.TARGET_MOVES -> ChallengeRules.targetMoves(size).let {
                            stringResource(R.string.challenge_target_desc, pluralStringResource(R.plurals.moves_count, it, it))
                        }
                        ChallengeType.TIME_ATTACK -> stringResource(R.string.challenge_time_desc, formatSecondsClock(ChallengeRules.timeLimitSeconds(size)))
                        ChallengeType.SURVIVAL -> stringResource(
                            R.string.challenge_survival_desc,
                            formatSecondsClock(SurvivalRules.baseBudgetSeconds(size)),
                            formatSecondsClock(SurvivalRules.rowBonusSeconds(size)),
                        )
                    }
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .selectable(selected = challenge == c, onClick = { challenge = c }, role = Role.RadioButton)
                            .padding(vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        RadioButton(selected = challenge == c, onClick = null)
                        Spacer(Modifier.size(8.dp))
                        Column {
                            Text(stringResource(challengeName(c)), style = MaterialTheme.typography.bodyLarge)
                            Text(desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(stringResource(R.string.setup_pass_and_play), style = MaterialTheme.typography.bodyLarge)
                    Text(
                        stringResource(R.string.setup_pass_and_play_desc),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Switch(checked = passAndPlay, onCheckedChange = { passAndPlay = it })
            }

            Spacer(Modifier.height(20.dp))
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(stringResource(R.string.setup_marathon), style = MaterialTheme.typography.bodyLarge)
                    Text(
                        stringResource(R.string.setup_marathon_desc),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Switch(checked = marathon, onCheckedChange = { marathon = it })
            }

            Spacer(Modifier.height(20.dp))
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(stringResource(R.string.setup_ghost), style = MaterialTheme.typography.bodyLarge)
                    Text(
                        stringResource(R.string.setup_ghost_desc),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Switch(checked = ghost, onCheckedChange = { ghost = it })
            }

            Spacer(Modifier.height(20.dp))
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(stringResource(R.string.setup_drill), style = MaterialTheme.typography.bodyLarge)
                    Text(
                        stringResource(R.string.setup_drill_desc),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Switch(checked = drillEnabled, onCheckedChange = { drillEnabled = it })
            }
            if (drillEnabled) {
                Spacer(Modifier.height(8.dp))
                Label(stringResource(R.string.setup_drill_row))
                SegmentedSelector(
                    options = RowDrills.drillRows(size),
                    selected = drillRow.coerceIn(0, size - 2),
                    onSelect = { drillRow = it },
                    label = { stringResource(R.string.drill_row_label, it + 1) },
                )
            }

            Spacer(Modifier.height(20.dp))
            Label(stringResource(R.string.seed_entry_label))
            OutlinedTextField(
                value = seedText,
                onValueChange = { seedText = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = !seedValid,
                placeholder = { Text(stringResource(R.string.seed_entry_hint)) },
                supportingText = {
                    Text(stringResource(if (seedValid) R.string.seed_entry_body else R.string.seed_entry_error))
                },
            )

            Spacer(Modifier.height(20.dp))
            Label(stringResource(R.string.challenge_entry_label))
            OutlinedTextField(
                value = challengeText,
                onValueChange = { challengeText = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = false,
                maxLines = 3,
                isError = !challengeValid,
                placeholder = { Text(stringResource(R.string.challenge_entry_hint)) },
                supportingText = {
                    Text(stringResource(if (challengeValid) R.string.challenge_entry_body else R.string.challenge_entry_error))
                },
            )

            Spacer(Modifier.height(20.dp))
            PrimaryButton(
                text = stringResource(R.string.action_start),
                icon = AppIcons.Play,
                onClick = {
                    onStart(
                        GameRoute.newGame(
                            GameConfig(size, mode, imageId.takeIf { mode == GameMode.IMAGE }, challenge, null),
                            seedCode = seedText.trim().takeIf { it.isNotEmpty() },
                            passAndPlay = passAndPlay,
                            challengeCode = challengeText.trim().takeIf { it.isNotEmpty() },
                            drillRow = if (drillEnabled) drillRow.coerceIn(0, size - 2) else -1,
                            marathon = marathon && !drillEnabled,
                            ghost = ghost && !drillEnabled,
                        ),
                    )
                },
                enabled = seedValid && challengeValid,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(16.dp))
        }
    }
}

fun challengeName(c: ChallengeType): Int = when (c) {
    ChallengeType.NORMAL -> R.string.challenge_normal
    ChallengeType.TARGET_MOVES -> R.string.challenge_target
    ChallengeType.TIME_ATTACK -> R.string.challenge_time
    ChallengeType.SURVIVAL -> R.string.challenge_survival
}

@Composable
private fun ThumbChoice(selected: Boolean, label: String, onClick: () -> Unit, content: @Composable () -> Unit) {
    val shape = RoundedCornerShape(14.dp)
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.size(width = 80.dp, height = 104.dp)) {
        Box(
            Modifier
                .clip(shape)
                .border(if (selected) 3.dp else 1.dp, if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant, shape)
                .semantics { this.selected = selected }
                .clickable(onClickLabel = label, role = Role.RadioButton, onClick = onClick),
        ) { content() }
        Text(label, style = MaterialTheme.typography.labelSmall, maxLines = 1)
    }
}

@Composable
private fun AddChoice(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.size(width = 80.dp, height = 104.dp)) {
        AppCard(Modifier.size(76.dp), shape = RoundedCornerShape(14.dp), onClick = onClick) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Icon(icon, null, tint = MaterialTheme.colorScheme.primary) }
        }
        Text(label, style = MaterialTheme.typography.labelSmall, maxLines = 1)
    }
}
