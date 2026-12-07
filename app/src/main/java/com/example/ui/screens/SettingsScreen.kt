package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Upload
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.localization.LocalAreStrings
import com.example.localization.formatNumber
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
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(
    state: AreUiState,
    onBack: () -> Unit,
    onSetLanguage: (Boolean) -> Unit,
    onSetDarkTheme: (Boolean) -> Unit,
    onSetSound: (Boolean) -> Unit,
    onSetMusic: (Boolean) -> Unit,
    onSetDailyGoal: (Int) -> Unit,
    onExportJson: suspend () -> String,
    onImportJson: (String, String, String) -> Unit,
    onShowMessage: (String) -> Unit,
    onReplayIntro: () -> Unit,
    onResetProgress: () -> Unit
) {
    val strings = LocalAreStrings.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var showResetConfirm by remember { mutableStateOf(false) }

    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            scope.launch {
                try {
                    val json = onExportJson()
                    context.contentResolver.openOutputStream(uri)?.use { out ->
                        out.write(json.toByteArray(Charsets.UTF_8))
                    }
                    onShowMessage(strings.backupExportedMsg)
                } catch (_: Exception) {
                    onShowMessage(strings.backupFailedMsg)
                }
            }
        }
    }

    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            try {
                val raw = context.contentResolver.openInputStream(uri)?.use { input ->
                    input.bufferedReader().readText()
                } ?: ""
                onImportJson(raw, strings.backupImportedMsg, strings.backupFailedMsg)
            } catch (_: Exception) {
                onShowMessage(strings.backupFailedMsg)
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Row(
                    modifier = Modifier
                        .widthIn(max = 640.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = DeepPurpleCard,
                        modifier = Modifier.size(48.dp)
                    ) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier.testTag("settings_back_button")
                        ) {
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = strings.back,
                                tint = WarmWhite
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = strings.settingsTitle,
                        style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            // Language (English LTR / Persian RTL)
            item {
                SettingsCard(title = strings.languageLabel) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        ChoiceChipButton(
                            label = strings.englishOption,
                            selected = !state.profile.isPersian,
                            onClick = { onSetLanguage(false) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("settings_lang_en")
                        )
                        ChoiceChipButton(
                            label = strings.persianOption,
                            selected = state.profile.isPersian,
                            onClick = { onSetLanguage(true) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("settings_lang_fa")
                        )
                    }
                }
            }

            // Dark / Light Mode
            item {
                SettingsCard(title = strings.appearanceLabel) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        ChoiceChipButton(
                            label = strings.darkModeLabel,
                            selected = state.profile.isDarkTheme,
                            icon = Icons.Rounded.DarkMode,
                            onClick = { onSetDarkTheme(true) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("settings_theme_dark")
                        )
                        ChoiceChipButton(
                            label = strings.lightModeLabel,
                            selected = !state.profile.isDarkTheme,
                            icon = Icons.Rounded.LightMode,
                            onClick = { onSetDarkTheme(false) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("settings_theme_light")
                        )
                    }
                }
            }

            // Sound & Music
            item {
                SettingsCard(title = strings.audioSection) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.VolumeUp, contentDescription = null, tint = LimeGreen)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(strings.soundEffectsLabel, color = WarmWhite, style = MaterialTheme.typography.bodyLarge)
                        }
                        Switch(
                            checked = state.profile.soundEnabled,
                            onCheckedChange = onSetSound,
                            colors = SwitchDefaults.colors(checkedThumbColor = DeepPurpleDark, checkedTrackColor = LimeGreen)
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.MusicNote, contentDescription = null, tint = SkyBlue)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(strings.musicLabel, color = WarmWhite, style = MaterialTheme.typography.bodyLarge)
                        }
                        Switch(
                            checked = state.profile.musicEnabled,
                            onCheckedChange = onSetMusic,
                            colors = SwitchDefaults.colors(checkedThumbColor = DeepPurpleDark, checkedTrackColor = SkyBlue)
                        )
                    }
                }
            }

            // Daily Goal
            item {
                SettingsCard(title = strings.dailyGoalSetting) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(5, 10, 15, 30).forEach { mins ->
                            ChoiceChipButton(
                                label = "${formatNumber(mins, strings.isPersian)} ${strings.minutesShort}",
                                selected = state.profile.dailyGoalMinutes == mins,
                                onClick = { onSetDailyGoal(mins) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // Data, Export, Import, Reset
            item {
                SettingsCard(title = strings.dataBackupSection) {
                    Text(
                        text = strings.localStorageNotice,
                        style = MaterialTheme.typography.bodyMedium,
                        color = WarmWhite.copy(alpha = 0.8f)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = { exportLauncher.launch("are_backup.json") },
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = LimeGreen, contentColor = DeepPurpleDark),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("settings_export_button")
                    ) {
                        Icon(Icons.Rounded.Upload, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(strings.exportProgress, fontWeight = FontWeight.ExtraBold)
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedButton(
                        onClick = { importLauncher.launch(arrayOf("application/json", "text/plain", "*/*")) },
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.5.dp, SkyBlue),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = SkyBlue),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("settings_import_button")
                    ) {
                        Icon(Icons.Rounded.Download, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(strings.importBackup, fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedButton(
                        onClick = onReplayIntro,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.5.dp, SunnyYellow),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = SunnyYellow),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Rounded.Replay, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(strings.replayIntro, fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedButton(
                        onClick = { showResetConfirm = true },
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.5.dp, CoralOrange),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = CoralOrange),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("settings_reset_button")
                    ) {
                        Icon(Icons.Rounded.DeleteForever, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(strings.resetProgress, fontWeight = FontWeight.Bold)
                    }
                }
            }

            // About ARE
            item {
                SettingsCard(title = strings.aboutAreTitle) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Info, contentDescription = null, tint = SunnyYellow)
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = strings.aboutAreBody,
                            style = MaterialTheme.typography.bodyMedium,
                            color = WarmWhite.copy(alpha = 0.88f)
                        )
                    }
                }
            }
        }
    }

    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            title = { Text(strings.resetConfirmTitle) },
            text = { Text(strings.resetConfirmBody) },
            confirmButton = {
                Button(
                    onClick = {
                        showResetConfirm = false
                        onResetProgress()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CoralOrange, contentColor = DeepPurpleDark)
                ) {
                    Text(strings.resetConfirmAction)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirm = false }) {
                    Text(strings.cancelLabel)
                }
            }
        )
    }
}

@Composable
private fun SettingsCard(
    title: String,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = Modifier
            .widthIn(max = 640.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = DeepPurpleCard,
        border = BorderStroke(1.5.dp, ElectricPurple.copy(alpha = 0.45f))
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                color = LimeGreen
            )
            Spacer(modifier = Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
private fun ChoiceChipButton(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        color = if (selected) LimeGreen else DeepPurpleDark,
        border = BorderStroke(1.5.dp, if (selected) WarmWhite else ElectricPurple.copy(alpha = 0.4f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (icon != null) {
                Icon(
                    icon,
                    contentDescription = null,
                    tint = if (selected) DeepPurpleDark else WarmWhite,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = if (selected) DeepPurpleDark else WarmWhite
            )
        }
    }
}
