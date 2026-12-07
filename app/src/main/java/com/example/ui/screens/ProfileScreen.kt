package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.localization.LocalAreStrings
import com.example.localization.formatNumber
import com.example.model.AreAccessory
import com.example.model.AreEvolutionStage
import com.example.model.AreExpression
import com.example.ui.components.AreMascot
import com.example.ui.theme.CoralOrange
import com.example.ui.theme.DeepPurple
import com.example.ui.theme.DeepPurpleCard
import com.example.ui.theme.DeepPurpleDark
import com.example.ui.theme.ElectricPurple
import com.example.ui.theme.LimeGreen
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.WarmWhite
import com.example.viewmodel.AreUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfileScreen(
    state: AreUiState,
    onUpdateNickname: (String) -> Unit,
    onSelectEvolution: (AreEvolutionStage) -> Unit,
    onSelectAccessory: (AreAccessory) -> Unit,
    onOpenSettings: () -> Unit,
    contentPadding: PaddingValues
) {
    val strings = LocalAreStrings.current
    val currentEvo = AreEvolutionStage.fromId(state.profile.selectedEvolutionId)
    val currentAcc = AreAccessory.fromId(state.profile.selectedAccessoryId)
    var showNicknameDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = contentPadding.calculateTopPadding() + 14.dp,
            bottom = contentPadding.calculateBottomPadding() + 16.dp
        ),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header + Settings Action
        item {
            Row(
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.profileTitle,
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Surface(
                    shape = CircleShape,
                    color = DeepPurpleCard,
                    border = BorderStroke(1.5.dp, ElectricPurple.copy(alpha = 0.5f))
                ) {
                    IconButton(
                        onClick = onOpenSettings,
                        modifier = Modifier.testTag("profile_settings_button")
                    ) {
                        Icon(
                            Icons.Rounded.Settings,
                            contentDescription = strings.openSettings,
                            tint = LimeGreen
                        )
                    }
                }
            }
        }

        // Player Showcase Card
        item {
            Surface(
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(30.dp),
                color = DeepPurple,
                border = BorderStroke(2.dp, LimeGreen),
                shadowElevation = 10.dp
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    AreMascot(
                        expression = AreExpression.GAMING,
                        evolutionStage = currentEvo,
                        accessory = currentAcc,
                        size = 150.dp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { showNicknameDialog = true }
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                            .testTag("profile_edit_nickname")
                    ) {
                        Text(
                            text = state.profile.nickname,
                            style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold),
                            color = WarmWhite
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            Icons.Rounded.Edit,
                            contentDescription = strings.editNickname,
                            tint = LimeGreen,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Text(
                        text = "${strings.levelLabel} ${formatNumber(state.level, strings.isPersian)} · ${if (strings.isPersian) currentEvo.titleFa else currentEvo.titleEn}",
                        style = MaterialTheme.typography.labelLarge,
                        color = SunnyYellow
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Stats Grid
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ProfileStatBox(
                            value = formatNumber(state.missionCompletions.size, strings.isPersian),
                            label = strings.completedMissionsStat,
                            accent = LimeGreen,
                            modifier = Modifier.weight(1f)
                        )
                        ProfileStatBox(
                            value = formatNumber(state.selectedSkills.size, strings.isPersian),
                            label = strings.activeSkillsStat,
                            accent = SkyBlue,
                            modifier = Modifier.weight(1f)
                        )
                        ProfileStatBox(
                            value = formatNumber(state.unlockedAchievements.size, strings.isPersian),
                            label = strings.badgesStat,
                            accent = SunnyYellow,
                            modifier = Modifier.weight(1f)
                        )
                        ProfileStatBox(
                            value = "${formatNumber(state.profile.streakDays, strings.isPersian)}${strings.daysUnit}",
                            label = strings.streakLabel,
                            accent = CoralOrange,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // Drip & Evolution Customization
        item {
            Surface(
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(26.dp),
                color = DeepPurpleCard,
                border = BorderStroke(1.5.dp, ElectricPurple.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = strings.customizeAreTitle,
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                        color = WarmWhite
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = strings.evolutionFormLabel,
                        style = MaterialTheme.typography.labelLarge,
                        color = LimeGreen
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AreEvolutionStage.entries.forEach { stage ->
                            val unlocked = state.level >= stage.requiredLevel
                            val active = currentEvo == stage
                            Surface(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable(enabled = unlocked) { onSelectEvolution(stage) },
                                shape = RoundedCornerShape(16.dp),
                                color = if (active) LimeGreen else DeepPurpleDark,
                                border = BorderStroke(
                                    1.5.dp,
                                    if (active) WarmWhite else if (unlocked) ElectricPurple else WarmWhite.copy(alpha = 0.15f)
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    if (!unlocked) {
                                        Icon(
                                            Icons.Rounded.Lock,
                                            contentDescription = null,
                                            tint = WarmWhite.copy(alpha = 0.45f),
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                    }
                                    Text(
                                        text = if (unlocked) {
                                            if (strings.isPersian) stage.titleFa else stage.titleEn
                                        } else {
                                            "${strings.levelLabel} ${formatNumber(stage.requiredLevel, strings.isPersian)}"
                                        },
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                        color = if (active) DeepPurpleDark else if (unlocked) WarmWhite else WarmWhite.copy(alpha = 0.45f)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = strings.accessoryLabel,
                        style = MaterialTheme.typography.labelLarge,
                        color = SunnyYellow
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AreAccessory.entries.forEach { acc ->
                            val unlocked = state.level >= acc.requiredLevel
                            val active = currentAcc == acc
                            Surface(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable(enabled = unlocked) { onSelectAccessory(acc) },
                                shape = RoundedCornerShape(16.dp),
                                color = if (active) SunnyYellow else DeepPurpleDark,
                                border = BorderStroke(
                                    1.5.dp,
                                    if (active) WarmWhite else if (unlocked) ElectricPurple else WarmWhite.copy(alpha = 0.15f)
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    if (!unlocked) {
                                        Icon(
                                            Icons.Rounded.Lock,
                                            contentDescription = null,
                                            tint = WarmWhite.copy(alpha = 0.45f),
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                    }
                                    Text(
                                        text = if (unlocked) {
                                            if (strings.isPersian) acc.nameFa else acc.nameEn
                                        } else {
                                            "${strings.levelLabel} ${formatNumber(acc.requiredLevel, strings.isPersian)}"
                                        },
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                        color = if (active) DeepPurpleDark else if (unlocked) WarmWhite else WarmWhite.copy(alpha = 0.45f)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showNicknameDialog) {
        var draft by remember { mutableStateOf(state.profile.nickname) }
        AlertDialog(
            onDismissRequest = { showNicknameDialog = false },
            title = { Text(strings.editNickname) },
            text = {
                OutlinedTextField(
                    value = draft,
                    onValueChange = { if (it.length <= 24) draft = it },
                    singleLine = true
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onUpdateNickname(draft)
                        showNicknameDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = LimeGreen, contentColor = DeepPurpleDark)
                ) {
                    Text(strings.saveLabel)
                }
            },
            dismissButton = {
                TextButton(onClick = { showNicknameDialog = false }) {
                    Text(strings.cancelLabel)
                }
            }
        )
    }
}

@Composable
private fun ProfileStatBox(
    value: String,
    label: String,
    accent: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = DeepPurpleDark.copy(alpha = 0.72f)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                color = accent
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = WarmWhite.copy(alpha = 0.78f)
            )
        }
    }
}
