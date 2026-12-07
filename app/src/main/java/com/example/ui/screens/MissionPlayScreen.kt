package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.audio.SoundEffects
import com.example.data.AreCatalog
import com.example.data.MissionCompletionResult
import com.example.localization.LocalAreStrings
import com.example.localization.formatNumber
import com.example.model.AreAccessory
import com.example.model.AreEvolutionStage
import com.example.model.AreExpression
import com.example.model.MissionChallenge
import com.example.model.MissionDef
import com.example.ui.components.AreMascot
import com.example.ui.components.AreSpeechBubble
import com.example.ui.components.ConfettiBurstOverlay
import com.example.ui.components.GamePrimaryButton
import com.example.ui.theme.CoralOrange
import com.example.ui.theme.DeepPurple
import com.example.ui.theme.DeepPurpleCard
import com.example.ui.theme.DeepPurpleDark
import com.example.ui.theme.ElectricPurple
import com.example.ui.theme.LimeGreen
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SuccessCheckedDark
import com.example.ui.theme.SuccessSurfaceDark
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.WarmWhite
import com.example.viewmodel.AreUiState

@Composable
fun MissionPlayScreen(
    missionId: String,
    state: AreUiState,
    onClose: () -> Unit,
    onSubmitSuccess: (MissionDef, Int, String) -> Unit,
    onDismissCelebration: () -> Unit
) {
    val strings = LocalAreStrings.current
    val haptics = LocalHapticFeedback.current
    val mission = AreCatalog.getMission(missionId) ?: AreCatalog.allWorlds.first().levels.first().missions.first()
    val world = AreCatalog.getWorld(mission.skillId)
    val evolution = AreEvolutionStage.fromId(state.profile.selectedEvolutionId)
    val accessory = AreAccessory.fromId(state.profile.selectedAccessoryId)

    var mistakes by remember(missionId) { mutableIntStateOf(0) }
    var feedbackHint by remember(missionId) { mutableStateOf<String?>(null) }
    var solvedExplanation by remember(missionId) { mutableStateOf<String?>(null) }
    var isSolved by remember(missionId) { mutableStateOf(false) }

    val mascotExpression = when {
        isSolved -> AreExpression.CELEBRATING
        feedbackHint != null -> AreExpression.ENCOURAGING
        else -> AreExpression.THINKING
    }

    val areMessage = when {
        solvedExplanation != null -> solvedExplanation!!
        feedbackHint != null -> feedbackHint!!
        else -> if (strings.isPersian) mission.areIntroFa else mission.areIntroEn
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepPurpleDark)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .widthIn(max = 640.dp)
                .align(Alignment.Center)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            // Top Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = DeepPurpleCard,
                    modifier = Modifier.size(48.dp)
                ) {
                    IconButton(
                        onClick = onClose,
                        modifier = Modifier.testTag("mission_close_button")
                    ) {
                        Icon(Icons.Rounded.Close, contentDescription = strings.back, tint = WarmWhite)
                    }
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (strings.isPersian) world.titleFa else world.titleEn,
                        style = MaterialTheme.typography.labelMedium,
                        color = world.primaryAccent
                    )
                    Text(
                        text = if (strings.isPersian) mission.titleFa else mission.titleEn,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = WarmWhite,
                        textAlign = TextAlign.Center
                    )
                }

                Surface(
                    shape = CircleShape,
                    color = DeepPurple
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.Bolt, contentDescription = null, tint = LimeGreen, modifier = Modifier.size(16.dp))
                        Text(
                            text = "+${formatNumber(mission.xpReward, strings.isPersian)}",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                            color = LimeGreen
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // ARE Speech Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AreMascot(
                    expression = mascotExpression,
                    evolutionStage = evolution,
                    accessory = accessory,
                    size = 94.dp
                )
                Spacer(modifier = Modifier.width(10.dp))
                AreSpeechBubble(
                    text = areMessage,
                    containerColor = if (isSolved) SuccessSurfaceDark else DeepPurpleCard,
                    contentColor = WarmWhite,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Interactive Activity Area
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                when (val ch = mission.challenge) {
                    is MissionChallenge.MultipleChoice -> MultipleChoiceChallengeView(
                        challenge = ch,
                        isSolved = isSolved,
                        onCorrect = {
                            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                            isSolved = true
                            feedbackHint = null
                            solvedExplanation = if (strings.isPersian) ch.explanationFa else ch.explanationEn
                            val stars = (3 - mistakes).coerceIn(1, 3)
                            onSubmitSuccess(mission, stars, "")
                        },
                        onWrong = {
                            mistakes++
                            SoundEffects.playWrong(state.profile.soundEnabled)
                            feedbackHint = if (strings.isPersian) ch.hintFa else ch.hintEn
                        }
                    )

                    is MissionChallenge.ColorBandit -> ColorBanditChallengeView(
                        challenge = ch,
                        isSolved = isSolved,
                        onCorrect = {
                            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                            isSolved = true
                            feedbackHint = null
                            solvedExplanation = if (strings.isPersian) ch.explanationFa else ch.explanationEn
                            val stars = (3 - mistakes).coerceIn(1, 3)
                            onSubmitSuccess(mission, stars, "")
                        },
                        onWrong = {
                            mistakes++
                            SoundEffects.playWrong(state.profile.soundEnabled)
                            feedbackHint = if (strings.isPersian) ch.hintFa else ch.hintEn
                        }
                    )

                    is MissionChallenge.PairMatch -> PairMatchChallengeView(
                        missionId = mission.id,
                        challenge = ch,
                        soundEnabled = state.profile.soundEnabled,
                        isSolved = isSolved,
                        onCorrectAll = {
                            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                            isSolved = true
                            feedbackHint = null
                            solvedExplanation = if (strings.isPersian) "همه جفت‌ها درست بود! کارت عالیه!" else "Every single pair nailed! Sharp mind!"
                            val stars = (3 - mistakes).coerceIn(1, 3)
                            onSubmitSuccess(mission, stars, "")
                        },
                        onMismatch = {
                            mistakes++
                            SoundEffects.playWrong(state.profile.soundEnabled)
                            feedbackHint = if (strings.isPersian) ch.hintFa else ch.hintEn
                        }
                    )

                    is MissionChallenge.SequenceOrder -> SequenceOrderChallengeView(
                        missionId = mission.id,
                        challenge = ch,
                        isSolved = isSolved,
                        onCorrect = {
                            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                            isSolved = true
                            feedbackHint = null
                            solvedExplanation = if (strings.isPersian) "ترتیب بی‌نقص بود!" else "Flawless sequence!"
                            val stars = (3 - mistakes).coerceIn(1, 3)
                            onSubmitSuccess(mission, stars, "")
                        },
                        onWrong = {
                            mistakes++
                            SoundEffects.playWrong(state.profile.soundEnabled)
                            feedbackHint = if (strings.isPersian) ch.hintFa else ch.hintEn
                        }
                    )

                    is MissionChallenge.PracticalBoss -> PracticalBossChallengeView(
                        missionId = mission.id,
                        challenge = ch,
                        isSolved = isSolved,
                        onCompleteBoss = { note ->
                            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                            isSolved = true
                            feedbackHint = null
                            solvedExplanation = if (strings.isPersian) "غول آخر شکست خورد! تو فوق‌العاده‌ای!" else "BOSS DEFEATED! Real-world action beats theory every time!"
                            onSubmitSuccess(mission, 3, note)
                        }
                    )
                }
            }
        }

        // Celebration & Level-Up Modal Overlay
        val result = state.lastCompletionResult
        if (result != null) {
            CelebrationOverlay(
                result = result,
                evolutionStage = AreEvolutionStage.fromId(state.profile.selectedEvolutionId),
                accessory = accessory,
                onDismiss = {
                    onDismissCelebration()
                    onClose()
                }
            )
        }
    }
}

@Composable
private fun MultipleChoiceChallengeView(
    challenge: MissionChallenge.MultipleChoice,
    isSolved: Boolean,
    onCorrect: () -> Unit,
    onWrong: () -> Unit
) {
    val strings = LocalAreStrings.current
    var selectedIdx by remember { mutableStateOf<Int?>(null) }
    val options = if (strings.isPersian) challenge.optionsFa else challenge.optionsEn

    Text(
        text = if (strings.isPersian) challenge.promptFa else challenge.promptEn,
        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
        color = WarmWhite
    )

    options.forEachIndexed { idx, option ->
        val selected = selectedIdx == idx
        val borderColor = when {
            isSolved && idx == challenge.correctIndex -> LimeGreen
            selected && idx != challenge.correctIndex -> CoralOrange
            selected -> SunnyYellow
            else -> ElectricPurple.copy(alpha = 0.5f)
        }
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .clickable(enabled = !isSolved) { selectedIdx = idx }
                .testTag("mc_option_$idx"),
            shape = RoundedCornerShape(20.dp),
            color = if (selected) DeepPurple else DeepPurpleCard,
            border = BorderStroke(if (selected) 2.5.dp else 1.5.dp, borderColor)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = if (selected) borderColor else DeepPurpleDark,
                    modifier = Modifier.size(32.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = ('A' + idx).toString(),
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                            color = if (selected) DeepPurpleDark else WarmWhite
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = option,
                    style = MaterialTheme.typography.bodyLarge,
                    color = WarmWhite
                )
            }
        }
    }

    Spacer(modifier = Modifier.height(6.dp))

    if (!isSolved) {
        GamePrimaryButton(
            text = strings.checkAnswer,
            enabled = selectedIdx != null,
            onClick = {
                if (selectedIdx == challenge.correctIndex) onCorrect() else onWrong()
            },
            modifier = Modifier.fillMaxWidth(),
            testTag = "mc_submit_button"
        )
    }
}

@Composable
private fun ColorBanditChallengeView(
    challenge: MissionChallenge.ColorBandit,
    isSolved: Boolean,
    onCorrect: () -> Unit,
    onWrong: () -> Unit
) {
    val strings = LocalAreStrings.current
    var selectedIdx by remember { mutableStateOf<Int?>(null) }
    val names = if (strings.isPersian) challenge.paletteNamesFa else challenge.paletteNamesEn

    Text(
        text = if (strings.isPersian) challenge.promptFa else challenge.promptEn,
        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
        color = WarmWhite
    )

    // Target color swatch hero card
    Surface(
        shape = RoundedCornerShape(26.dp),
        color = Color(challenge.targetColorHex),
        border = BorderStroke(3.dp, WarmWhite),
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Surface(
                shape = CircleShape,
                color = DeepPurpleDark.copy(alpha = 0.78f)
            ) {
                Text(
                    text = if (strings.isPersian) challenge.targetColorNameFa else challenge.targetColorNameEn,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = WarmWhite,
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
                )
            }
        }
    }

    // 2x2 Palette options
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        for (rowIdx in 0 until 2) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                for (colIdx in 0 until 2) {
                    val idx = rowIdx * 2 + colIdx
                    val hex = challenge.paletteOptionsHex[idx]
                    val selected = selectedIdx == idx
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .height(100.dp)
                            .clip(RoundedCornerShape(22.dp))
                            .clickable(enabled = !isSolved) { selectedIdx = idx }
                            .testTag("color_option_$idx"),
                        shape = RoundedCornerShape(22.dp),
                        color = Color(hex),
                        border = BorderStroke(
                            width = if (selected) 4.dp else 1.5.dp,
                            color = if (selected) WarmWhite else DeepPurpleDark
                        )
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(10.dp),
                            contentAlignment = Alignment.BottomCenter
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = DeepPurpleDark.copy(alpha = 0.8f)
                            ) {
                                Text(
                                    text = names[idx],
                                    style = MaterialTheme.typography.labelMedium,
                                    color = WarmWhite,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (!isSolved) {
        GamePrimaryButton(
            text = strings.checkAnswer,
            enabled = selectedIdx != null,
            onClick = {
                if (selectedIdx == challenge.correctIndex) onCorrect() else onWrong()
            },
            modifier = Modifier.fillMaxWidth(),
            testTag = "color_submit_button"
        )
    }
}

@Composable
private fun PairMatchChallengeView(
    missionId: String,
    challenge: MissionChallenge.PairMatch,
    soundEnabled: Boolean,
    isSolved: Boolean,
    onCorrectAll: () -> Unit,
    onMismatch: () -> Unit
) {
    val strings = LocalAreStrings.current
    val shuffledRight = remember(missionId) { challenge.pairs.shuffled() }
    var selectedLeftId by remember(missionId) { mutableStateOf<String?>(null) }
    val matchedIds = remember(missionId) { mutableStateListOf<String>() }

    Text(
        text = if (strings.isPersian) challenge.promptFa else challenge.promptEn,
        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
        color = WarmWhite
    )
    Text(
        text = strings.pairMatchHint,
        style = MaterialTheme.typography.bodyMedium,
        color = SkyBlue
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            challenge.pairs.forEach { item ->
                val matched = item.id in matchedIds
                val active = selectedLeftId == item.id
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(enabled = !matched && !isSolved) {
                            selectedLeftId = item.id
                        }
                        .testTag("pair_left_${item.id}"),
                    shape = RoundedCornerShape(18.dp),
                    color = when {
                        matched -> LimeGreen.copy(alpha = 0.25f)
                        active -> ElectricPurple
                        else -> DeepPurpleCard
                    },
                    border = BorderStroke(
                        2.dp,
                        when {
                            matched -> LimeGreen
                            active -> SunnyYellow
                            else -> ElectricPurple.copy(alpha = 0.5f)
                        }
                    )
                ) {
                    Text(
                        text = if (strings.isPersian) item.leftFa else item.leftEn,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = if (matched) LimeGreen else WarmWhite,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }
        }

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            shuffledRight.forEach { item ->
                val matched = item.id in matchedIds
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(enabled = !matched && !isSolved && selectedLeftId != null) {
                            if (selectedLeftId == item.id) {
                                SoundEffects.playTap(soundEnabled)
                                matchedIds.add(item.id)
                                selectedLeftId = null
                                if (matchedIds.size == challenge.pairs.size) {
                                    onCorrectAll()
                                }
                            } else {
                                selectedLeftId = null
                                onMismatch()
                            }
                        }
                        .testTag("pair_right_${item.id}"),
                    shape = RoundedCornerShape(18.dp),
                    color = if (matched) LimeGreen.copy(alpha = 0.25f) else DeepPurpleCard,
                    border = BorderStroke(
                        2.dp,
                        if (matched) LimeGreen else SkyBlue.copy(alpha = 0.5f)
                    )
                ) {
                    Text(
                        text = if (strings.isPersian) item.rightFa else item.rightEn,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = if (matched) LimeGreen else WarmWhite,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun SequenceOrderChallengeView(
    missionId: String,
    challenge: MissionChallenge.SequenceOrder,
    isSolved: Boolean,
    onCorrect: () -> Unit,
    onWrong: () -> Unit
) {
    val strings = LocalAreStrings.current
    val correctSteps = if (strings.isPersian) challenge.stepsFa else challenge.stepsEn
    val shuffledPool = remember(missionId, strings.isPersian) { correctSteps.shuffled() }
    val placedSteps = remember(missionId, strings.isPersian) { mutableStateListOf<String>() }

    Text(
        text = if (strings.isPersian) challenge.promptFa else challenge.promptEn,
        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
        color = WarmWhite
    )
    Text(
        text = strings.stepOrderHint,
        style = MaterialTheme.typography.bodyMedium,
        color = SkyBlue
    )

    // Placed slots 1..N
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        correctSteps.indices.forEach { slotIdx ->
            val placed = placedSteps.getOrNull(slotIdx)
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .clickable(enabled = placed != null && !isSolved) {
                        if (placed != null) placedSteps.removeAt(slotIdx)
                    },
                shape = RoundedCornerShape(18.dp),
                color = if (placed != null) ElectricPurple.copy(alpha = 0.45f) else DeepPurpleDark,
                border = BorderStroke(
                    1.5.dp,
                    if (isSolved) LimeGreen else if (placed != null) SunnyYellow else WarmWhite.copy(alpha = 0.2f)
                )
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = if (placed != null) SunnyYellow else DeepPurpleCard,
                        modifier = Modifier.size(28.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = formatNumber(slotIdx + 1, strings.isPersian),
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                                color = if (placed != null) DeepPurpleDark else WarmWhite
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = placed ?: "...",
                        style = MaterialTheme.typography.bodyLarge,
                        color = if (placed != null) WarmWhite else WarmWhite.copy(alpha = 0.4f)
                    )
                }
            }
        }
    }

    // Available step chips
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        shuffledPool.forEachIndexed { idx, stepText ->
            val alreadyPlaced = stepText in placedSteps
            if (!alreadyPlaced) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .clickable(enabled = !isSolved) {
                            placedSteps.add(stepText)
                        }
                        .testTag("seq_step_$idx"),
                    shape = RoundedCornerShape(16.dp),
                    color = DeepPurpleCard,
                    border = BorderStroke(1.5.dp, LimeGreen.copy(alpha = 0.6f))
                ) {
                    Text(
                        text = stepText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = WarmWhite,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }
        }
    }

    if (!isSolved) {
        GamePrimaryButton(
            text = strings.checkAnswer,
            enabled = placedSteps.size == correctSteps.size,
            onClick = {
                if (placedSteps.toList() == correctSteps) onCorrect() else onWrong()
            },
            modifier = Modifier.fillMaxWidth(),
            testTag = "seq_submit_button"
        )
    }
}

@Composable
private fun PracticalBossChallengeView(
    missionId: String,
    challenge: MissionChallenge.PracticalBoss,
    isSolved: Boolean,
    onCompleteBoss: (String) -> Unit
) {
    val strings = LocalAreStrings.current
    val items = if (strings.isPersian) challenge.checklistFa else challenge.checklistEn
    val checkedStates = remember(missionId) { mutableStateListOf<Boolean>().apply { repeat(items.size) { add(false) } } }
    var reflectionNote by remember(missionId) { mutableStateOf("") }

    Text(
        text = if (strings.isPersian) challenge.promptFa else challenge.promptEn,
        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
        color = WarmWhite
    )

    items.forEachIndexed { idx, text ->
        val checked = checkedStates[idx]
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .clickable(enabled = !isSolved) { checkedStates[idx] = !checked }
                .testTag("boss_check_$idx"),
            shape = RoundedCornerShape(18.dp),
            color = if (checked) SuccessCheckedDark else DeepPurpleCard,
            border = BorderStroke(1.5.dp, if (checked) LimeGreen else CoralOrange.copy(alpha = 0.6f))
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = checked,
                    onCheckedChange = { if (!isSolved) checkedStates[idx] = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = LimeGreen,
                        checkmarkColor = DeepPurpleDark,
                        uncheckedColor = WarmWhite
                    )
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyLarge,
                    color = WarmWhite
                )
            }
        }
    }

    OutlinedTextField(
        value = reflectionNote,
        onValueChange = { reflectionNote = it },
        enabled = !isSolved,
        label = { Text(strings.reflectionLabel) },
        placeholder = { Text(if (strings.isPersian) challenge.reflectionPromptFa else challenge.reflectionPromptEn) },
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = LimeGreen,
            unfocusedBorderColor = ElectricPurple,
            focusedTextColor = WarmWhite,
            unfocusedTextColor = WarmWhite,
            focusedLabelColor = LimeGreen,
            unfocusedLabelColor = WarmWhite.copy(alpha = 0.7f)
        ),
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth()
    )

    if (!isSolved) {
        GamePrimaryButton(
            text = strings.completeBossAction,
            enabled = checkedStates.all { it },
            containerColor = SunnyYellow,
            onClick = { onCompleteBoss(reflectionNote) },
            modifier = Modifier.fillMaxWidth(),
            testTag = "boss_complete_button"
        )
    }
}

@Composable
private fun CelebrationOverlay(
    result: MissionCompletionResult,
    evolutionStage: AreEvolutionStage,
    accessory: AreAccessory,
    onDismiss: () -> Unit
) {
    val strings = LocalAreStrings.current
    val leveledUp = result.newLevel > result.oldLevel

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepPurpleDark.copy(alpha = 0.9f)),
        contentAlignment = Alignment.Center
    ) {
        ConfettiBurstOverlay(visible = true)

        AnimatedVisibility(
            visible = true,
            enter = scaleIn() + fadeIn()
        ) {
            Surface(
                modifier = Modifier
                    .padding(24.dp)
                    .widthIn(max = 460.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(32.dp),
                color = DeepPurple,
                border = BorderStroke(3.dp, if (leveledUp) SunnyYellow else LimeGreen),
                shadowElevation = 20.dp
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    AreMascot(
                        expression = if (leveledUp) AreExpression.LEVEL_UP else AreExpression.CELEBRATING,
                        evolutionStage = evolutionStage,
                        accessory = accessory,
                        size = 155.dp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = if (leveledUp) strings.levelUpTitle else strings.missionCompleteTitle,
                        style = MaterialTheme.typography.displayMedium,
                        color = if (leveledUp) SunnyYellow else LimeGreen,
                        textAlign = TextAlign.Center
                    )

                    if (leveledUp) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${strings.levelLabel} ${formatNumber(result.newLevel, strings.isPersian)} · ${if (strings.isPersian) evolutionStage.titleFa else evolutionStage.titleEn}",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                            color = WarmWhite
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Stars
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        repeat(3) {
                            Icon(
                                Icons.Rounded.Star,
                                contentDescription = null,
                                tint = SunnyYellow,
                                modifier = Modifier.size(34.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Surface(
                        shape = CircleShape,
                        color = LimeGreen
                    ) {
                        Text(
                            text = "+${formatNumber(result.xpGained, strings.isPersian)} ${strings.xpLabel}",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                            color = DeepPurpleDark,
                            modifier = Modifier.padding(horizontal = 22.dp, vertical = 8.dp)
                        )
                    }

                    if (result.newlyUnlockedBadges.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(12.dp))
                        result.newlyUnlockedBadges.forEach { badgeId ->
                            val badge = AreCatalog.achievements.firstOrNull { it.id == badgeId }
                            if (badge != null) {
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = DeepPurpleCard,
                                    border = BorderStroke(1.5.dp, badge.badgeColor),
                                    modifier = Modifier.padding(vertical = 3.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            Icons.Rounded.CheckCircle,
                                            contentDescription = null,
                                            tint = badge.badgeColor,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = if (strings.isPersian) badge.titleFa else badge.titleEn,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = WarmWhite
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    GamePrimaryButton(
                        text = strings.awesomeButton,
                        onClick = onDismiss,
                        containerColor = if (leveledUp) SunnyYellow else LimeGreen,
                        modifier = Modifier.fillMaxWidth(),
                        testTag = "celebration_continue_button"
                    )
                }
            }
        }
    }
}
