package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.AreCatalog
import com.example.localization.LocalAreStrings
import com.example.localization.formatNumber
import com.example.model.AreAccessory
import com.example.model.AreEvolutionStage
import com.example.model.AreExpression
import com.example.model.SkillId
import com.example.model.SkillWorld
import com.example.ui.components.AreMascot
import com.example.ui.components.AreSpeechBubble
import com.example.ui.components.GamePrimaryButton
import com.example.ui.components.XpProgressBar
import com.example.ui.components.backdropDrawableFor
import com.example.ui.components.skillIconFor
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

@Composable
fun HomeScreen(
    state: AreUiState,
    onOpenWorld: (SkillId) -> Unit,
    onStartDailyChallenge: (String) -> Unit,
    onOpenExplore: () -> Unit,
    contentPadding: PaddingValues
) {
    val strings = LocalAreStrings.current
    val evolution = AreEvolutionStage.fromId(state.profile.selectedEvolutionId)
    val accessory = AreAccessory.fromId(state.profile.selectedAccessoryId)
    val selectedWorlds = state.selectedSkills.map { AreCatalog.getWorld(it) }

    val dynamicGreeting = when {
        state.missionCompletions.isEmpty() ->
            if (strings.isPersian) "آماده‌ای یه کم آشوب بسازیم؟" else "Ready for some chaos?"
        state.levelProgress >= 0.7f ->
            if (strings.isPersian) "لول بعدی همین بغل منتظرته!" else "Your next level is waiting!"
        state.profile.streakDays >= 3 ->
            if (strings.isPersian) "عجب آتیشی به پا کردی! ادامه بده!" else "Streak on fire! Keep climbing!"
        else ->
            if (strings.isPersian) "بیا امروز تو یه مهارت بهتر شیم!" else "Let's get better at something today!"
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = contentPadding.calculateTopPadding() + 12.dp,
            bottom = contentPadding.calculateBottomPadding() + 16.dp
        ),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // TOP HERO: ARE Mascot + Greeting + Level / XP / Streak + XP Bar
        item {
            Surface(
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(30.dp),
                color = DeepPurple,
                border = BorderStroke(2.dp, ElectricPurple.copy(alpha = 0.6f)),
                shadowElevation = 10.dp
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AreMascot(
                            expression = if (state.isTodayChallengeDone) AreExpression.CELEBRATING else AreExpression.IDLE,
                            evolutionStage = evolution,
                            accessory = accessory,
                            size = 112.dp
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = state.profile.nickname,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = LimeGreen,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            AreSpeechBubble(
                                text = dynamicGreeting,
                                containerColor = DeepPurpleCard,
                                contentColor = WarmWhite
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Stats Pills: Level, Total XP, Daily Streak
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        StatPill(
                            icon = Icons.Rounded.Star,
                            iconTint = SunnyYellow,
                            label = "${strings.levelLabel} ${formatNumber(state.level, strings.isPersian)}",
                            modifier = Modifier.weight(1f)
                        )
                        StatPill(
                            icon = Icons.Rounded.Bolt,
                            iconTint = LimeGreen,
                            label = "${formatNumber(state.profile.totalXp, strings.isPersian)} ${strings.xpLabel}",
                            modifier = Modifier.weight(1f)
                        )
                        StatPill(
                            icon = Icons.Rounded.LocalFireDepartment,
                            iconTint = CoralOrange,
                            label = "${formatNumber(state.profile.streakDays, strings.isPersian)}${strings.daysUnit}",
                            modifier = Modifier.weight(0.9f)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = strings.nextLevelLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = WarmWhite.copy(alpha = 0.8f)
                        )
                        Text(
                            text = "${formatNumber(state.xpIntoLevel, strings.isPersian)} / ${formatNumber(state.xpForLevelSpan, strings.isPersian)} ${strings.xpLabel}",
                            style = MaterialTheme.typography.labelMedium,
                            color = LimeGreen
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    XpProgressBar(progress = state.levelProgress)
                }
            }
        }

        // FEATURED: TODAY'S CHALLENGE
        item {
            val challenge = state.todayChallenge
            val world = AreCatalog.getWorld(challenge.skillId)
            Surface(
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(28.dp))
                    .clickable { onStartDailyChallenge(challenge.missionId) }
                    .testTag("home_daily_challenge_card"),
                shape = RoundedCornerShape(28.dp),
                color = ElectricPurple,
                border = BorderStroke(2.dp, SunnyYellow),
                shadowElevation = 10.dp
            ) {
                Box(
                    modifier = Modifier.background(
                        Brush.linearGradient(
                            listOf(ElectricPurple, DeepPurpleCard)
                        )
                    )
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = if (state.isTodayChallengeDone) LimeGreen else SunnyYellow
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = if (state.isTodayChallengeDone) Icons.Rounded.CheckCircle else Icons.Rounded.Bolt,
                                        contentDescription = null,
                                        tint = DeepPurpleDark,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = if (state.isTodayChallengeDone) strings.completedBadge else strings.todaysChallengeTitle,
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                                        color = DeepPurpleDark
                                    )
                                }
                            }

                            Surface(
                                shape = CircleShape,
                                color = DeepPurpleDark.copy(alpha = 0.7f)
                            ) {
                                Text(
                                    text = "+${formatNumber(challenge.xpReward, strings.isPersian)} ${strings.xpLabel}",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                                    color = LimeGreen,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = if (strings.isPersian) challenge.titleFa else challenge.titleEn,
                            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                            color = WarmWhite
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (strings.isPersian) challenge.objectiveFa else challenge.objectiveEn,
                            style = MaterialTheme.typography.bodyMedium,
                            color = WarmWhite.copy(alpha = 0.88f)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = DeepPurpleDark.copy(alpha = 0.55f)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "“${if (strings.isPersian) challenge.areQuoteFa else challenge.areQuoteEn}”",
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                    color = SunnyYellow,
                                    modifier = Modifier.weight(1f)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        Icons.Rounded.Schedule,
                                        contentDescription = null,
                                        tint = SkyBlue,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "${formatNumber(challenge.durationMinutes, strings.isPersian)} ${strings.minutesShort}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = SkyBlue
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = skillIconFor(world.id),
                                    contentDescription = null,
                                    tint = world.primaryAccent,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (strings.isPersian) world.titleFa else world.titleEn,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = WarmWhite
                                )
                            }

                            Button(
                                onClick = { onStartDailyChallenge(challenge.missionId) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = LimeGreen,
                                    contentColor = DeepPurpleDark
                                ),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.testTag("home_daily_play_button")
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = strings.playNow,
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold)
                                )
                            }
                        }
                    }
                }
            }
        }

        // MAIN SECTION: YOUR ADVENTURES
        item {
            Row(
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.yourAdventuresTitle,
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }

        if (selectedWorlds.isEmpty()) {
            item {
                Surface(
                    modifier = Modifier
                        .widthIn(max = 640.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            Icons.Rounded.Explore,
                            contentDescription = null,
                            tint = ElectricPurple,
                            modifier = Modifier.size(44.dp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = strings.noSkillsSelectedTitle,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = strings.noSkillsSelectedBody,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        GamePrimaryButton(
                            text = strings.pickSkillsAction,
                            onClick = onOpenExplore,
                            testTag = "home_explore_cta"
                        )
                    }
                }
            }
        } else {
            items(selectedWorlds, key = { it.id.id }) { world ->
                AdventureSkillCard(
                    world = world,
                    completedMissionIds = state.missionCompletions.keys,
                    onClick = { onOpenWorld(world.id) }
                )
            }
        }
    }
}

@Composable
private fun StatPill(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconTint: Color,
    label: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = DeepPurpleDark.copy(alpha = 0.72f)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                color = WarmWhite,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun AdventureSkillCard(
    world: SkillWorld,
    completedMissionIds: Set<String>,
    onClick: () -> Unit
) {
    val strings = LocalAreStrings.current
    val allMissions = world.levels.flatMap { it.missions }
    val doneCount = allMissions.count { it.id in completedMissionIds }
    val totalCount = allMissions.size.coerceAtLeast(1)
    val percent = ((doneCount.toFloat() / totalCount) * 100).toInt()
    val currentLevel = world.levels.firstOrNull { lvl ->
        lvl.missions.any { it.id !in completedMissionIds }
    } ?: world.levels.last()

    Surface(
        modifier = Modifier
            .widthIn(max = 640.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(26.dp))
            .clickable { onClick() }
            .testTag("adventure_card_${world.id.id}"),
        shape = RoundedCornerShape(26.dp),
        color = DeepPurpleCard,
        border = BorderStroke(2.dp, world.primaryAccent.copy(alpha = 0.7f)),
        shadowElevation = 8.dp
    ) {
        Box {
            Image(
                painter = painterResource(id = backdropDrawableFor(world.backdropType)),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .matchParentSize()
                    .alpha(0.24f)
            )
            Column(modifier = Modifier.padding(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = world.primaryAccent
                        ) {
                            Icon(
                                imageVector = skillIconFor(world.id),
                                contentDescription = null,
                                tint = DeepPurpleDark,
                                modifier = Modifier
                                    .padding(10.dp)
                                    .size(26.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = if (strings.isPersian) world.titleFa else world.titleEn,
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                                color = WarmWhite,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${strings.levelLabel} ${currentLevel.code} · ${if (strings.isPersian) currentLevel.titleFa else currentLevel.titleEn}",
                                style = MaterialTheme.typography.labelMedium,
                                color = world.primaryAccent,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Surface(
                        shape = CircleShape,
                        color = DeepPurpleDark.copy(alpha = 0.8f)
                    ) {
                        Text(
                            text = "${formatNumber(percent, strings.isPersian)}%",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                            color = LimeGreen,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                XpProgressBar(
                    progress = doneCount.toFloat() / totalCount,
                    fillColor = world.primaryAccent,
                    heightDp = 10
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${formatNumber(doneCount, strings.isPersian)}/${formatNumber(totalCount, strings.isPersian)} ${strings.missionsDoneFormat}",
                        style = MaterialTheme.typography.labelMedium,
                        color = WarmWhite.copy(alpha = 0.85f)
                    )

                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = world.primaryAccent
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = strings.continueText,
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                                color = DeepPurpleDark
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = DeepPurpleDark,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
