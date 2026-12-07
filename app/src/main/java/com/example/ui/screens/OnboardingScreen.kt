package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.AreCatalog
import com.example.localization.LocalAreStrings
import com.example.localization.formatNumber
import com.example.model.AreExpression
import com.example.model.SkillId
import com.example.ui.components.AreMascot
import com.example.ui.components.AreSpeechBubble
import com.example.ui.components.FloatingStarsBackdrop
import com.example.ui.components.GamePrimaryButton
import com.example.ui.components.skillIconFor
import com.example.ui.theme.DeepPurple
import com.example.ui.theme.DeepPurpleCard
import com.example.ui.theme.DeepPurpleDark
import com.example.ui.theme.ElectricPurple
import com.example.ui.theme.LimeGreen
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.WarmWhite

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OnboardingScreen(
    initialSelected: List<SkillId>,
    initialDailyMinutes: Int,
    onComplete: (Set<SkillId>, Int) -> Unit,
    onSkip: () -> Unit
) {
    val strings = LocalAreStrings.current
    var selectedSkills by remember {
        mutableStateOf(
            if (initialSelected.isNotEmpty()) initialSelected.toSet()
            else setOf(SkillId.GRAPHIC_DESIGN, SkillId.CODING)
        )
    }
    var dailyMinutes by remember { mutableIntStateOf(initialDailyMinutes) }
    var lastClickedSkill by remember { mutableStateOf<SkillId?>(null) }

    val reactionExpression = when {
        selectedSkills.size >= 5 -> AreExpression.SURPRISED
        lastClickedSkill != null -> AreExpression.EXCITED
        else -> AreExpression.IDLE
    }

    val areReactionQuote = when {
        selectedSkills.isEmpty() -> if (strings.isPersian) "یه دونه بردار، قول می‌دم خوش بگذره!" else "Pick at least one, trust me!"
        selectedSkills.size >= 5 -> if (strings.isPersian) "اوه! عجب تیم خفنی جمع کردی!" else "Whoa! Building an unstoppable skill squad!"
        else -> if (strings.isPersian) "${formatNumber(selectedSkills.size, true)} ${strings.selectedCountSuffix} — بزن بریم!" else "${selectedSkills.size} ${strings.selectedCountSuffix} — solid taste!"
    }

    Box(modifier = Modifier.fillMaxSize()) {
        FloatingStarsBackdrop(baseColor = DeepPurple, secondaryColor = DeepPurpleDark)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .widthIn(max = 640.dp)
                .align(Alignment.Center)
                .padding(horizontal = 18.dp, vertical = 12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = LimeGreen
                ) {
                    Text(
                        text = "ARE",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = DeepPurpleDark,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
                TextButton(
                    onClick = onSkip,
                    modifier = Modifier.testTag("onboarding_skip_button")
                ) {
                    Text(
                        text = strings.skip,
                        style = MaterialTheme.typography.labelLarge,
                        color = WarmWhite.copy(alpha = 0.8f)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // ARE speech bubble + mascot reaction
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AreMascot(
                        expression = reactionExpression,
                        size = 104.dp
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    AreSpeechBubble(
                        text = "${strings.onboardingQuestion}\n$areReactionQuote",
                        containerColor = DeepPurpleCard,
                        contentColor = WarmWhite,
                        modifier = Modifier.weight(1f)
                    )
                }

                Text(
                    text = strings.onboardingSub,
                    style = MaterialTheme.typography.bodyMedium,
                    color = WarmWhite.copy(alpha = 0.82f)
                )

                // All 14 Skill Cards
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AreCatalog.allWorlds.forEach { world ->
                        val isSelected = world.id in selectedSkills
                        val bgColor by animateColorAsState(
                            targetValue = if (isSelected) world.primaryAccent else DeepPurpleCard,
                            label = "skill_chip_bg"
                        )
                        val textColor = if (isSelected) DeepPurpleDark else WarmWhite

                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .clickable {
                                    lastClickedSkill = world.id
                                    selectedSkills = if (isSelected) {
                                        selectedSkills - world.id
                                    } else {
                                        selectedSkills + world.id
                                    }
                                }
                                .testTag("onboarding_skill_${world.id.id}"),
                            shape = RoundedCornerShape(20.dp),
                            color = bgColor,
                            border = BorderStroke(
                                width = if (isSelected) 2.5.dp else 1.dp,
                                color = if (isSelected) WarmWhite else world.primaryAccent.copy(alpha = 0.45f)
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = skillIconFor(world.id),
                                    contentDescription = null,
                                    tint = if (isSelected) DeepPurpleDark else world.primaryAccent,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (strings.isPersian) world.titleFa else world.titleEn,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = textColor,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                if (isSelected) {
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = DeepPurpleDark,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Daily Play Time Picker
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = DeepPurpleCard,
                    border = BorderStroke(1.5.dp, ElectricPurple.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Rounded.Schedule,
                                contentDescription = null,
                                tint = SunnyYellow,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = strings.dailyGoalTitle,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = WarmWhite
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf(5, 10, 15, 30).forEach { mins ->
                                val active = dailyMinutes == mins
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(16.dp))
                                        .clickable { dailyMinutes = mins }
                                        .testTag("goal_$mins"),
                                    shape = RoundedCornerShape(16.dp),
                                    color = if (active) SunnyYellow else DeepPurpleDark,
                                    border = BorderStroke(
                                        1.5.dp,
                                        if (active) WarmWhite else ElectricPurple.copy(alpha = 0.4f)
                                    )
                                ) {
                                    Column(
                                        modifier = Modifier.padding(vertical = 10.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(
                                            text = formatNumber(mins, strings.isPersian),
                                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                                            color = if (active) DeepPurpleDark else WarmWhite
                                        )
                                        Text(
                                            text = strings.minutesShort,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (active) DeepPurpleDark else WarmWhite.copy(alpha = 0.7f)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            GamePrimaryButton(
                text = strings.startAdventure,
                onClick = { onComplete(selectedSkills, dailyMinutes) },
                enabled = selectedSkills.isNotEmpty(),
                icon = Icons.Rounded.PlayArrow,
                modifier = Modifier.fillMaxWidth(),
                testTag = "onboarding_start_button"
            )
        }
    }
}
