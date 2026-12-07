package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Whatshot
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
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
import com.example.model.MissionDef
import com.example.model.SkillId
import com.example.ui.components.AreMascot
import com.example.ui.components.AreSpeechBubble
import com.example.ui.components.backdropDrawableFor
import com.example.ui.components.skillIconFor
import com.example.ui.theme.BossSurfaceDark
import com.example.ui.theme.CoralOrange
import com.example.ui.theme.DeepPurple
import com.example.ui.theme.DeepPurpleCard
import com.example.ui.theme.DeepPurpleDark
import com.example.ui.theme.LimeGreen
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.WarmWhite
import com.example.viewmodel.AreUiState

@Composable
fun SkillWorldScreen(
    skillId: SkillId,
    state: AreUiState,
    onBack: () -> Unit,
    onStartMission: (String) -> Unit
) {
    val strings = LocalAreStrings.current
    val world = AreCatalog.getWorld(skillId)
    val evolution = AreEvolutionStage.fromId(state.profile.selectedEvolutionId)
    val accessory = AreAccessory.fromId(state.profile.selectedAccessoryId)
    val orderedMissions = world.levels.flatMap { it.missions }

    // Unlock logic: mission 0 is always unlocked; mission i is unlocked if mission i-1 is completed
    val unlockedSet = buildSet {
        orderedMissions.forEachIndexed { idx, mission ->
            if (idx == 0 || orderedMissions[idx - 1].id in state.missionCompletions) {
                add(mission.id)
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepPurpleDark)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // World Hero Banner
            item {
                Surface(
                    modifier = Modifier
                        .widthIn(max = 640.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(30.dp),
                    border = BorderStroke(2.dp, world.primaryAccent),
                    shadowElevation = 12.dp
                ) {
                    Box(modifier = Modifier.height(210.dp)) {
                        Image(
                            painter = painterResource(id = backdropDrawableFor(world.backdropType)),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(
                                            DeepPurpleDark.copy(alpha = 0.55f),
                                            DeepPurpleDark.copy(alpha = 0.92f)
                                        )
                                    )
                                )
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = DeepPurpleDark.copy(alpha = 0.78f),
                                    modifier = Modifier.size(48.dp)
                                ) {
                                    IconButton(
                                        onClick = onBack,
                                        modifier = Modifier.testTag("world_back_button")
                                    ) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                            contentDescription = strings.back,
                                            tint = WarmWhite
                                        )
                                    }
                                }

                                Surface(
                                    shape = CircleShape,
                                    color = world.primaryAccent
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = skillIconFor(world.id),
                                            contentDescription = null,
                                            tint = DeepPurpleDark,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = if (strings.isPersian) world.titleFa else world.titleEn,
                                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                                            color = DeepPurpleDark
                                        )
                                    }
                                }
                            }

                            Column {
                                Text(
                                    text = if (strings.isPersian) world.worldNameFa else world.worldNameEn,
                                    style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.ExtraBold),
                                    color = WarmWhite
                                )
                                Text(
                                    text = if (strings.isPersian) world.taglineFa else world.taglineEn,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = WarmWhite.copy(alpha = 0.88f)
                                )
                            }
                        }
                    }
                }
            }

            // ARE cheering at the start of the adventure map
            item {
                Row(
                    modifier = Modifier
                        .widthIn(max = 640.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AreMascot(
                        expression = AreExpression.EXCITED,
                        evolutionStage = evolution,
                        accessory = accessory,
                        size = 86.dp
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    AreSpeechBubble(
                        text = if (strings.isPersian)
                            "هر مرحله رو فتح کن تا مأموریت بعدی و غول آخر باز بشه!"
                        else
                            "Beat each mission node to unlock the next challenge & boss!",
                        containerColor = DeepPurpleCard,
                        contentColor = WarmWhite,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Levels & Winding Game Map
            itemsIndexed(world.levels, key = { _, lvl -> lvl.levelNumber }) { lvlIndex, level ->
                Column(
                    modifier = Modifier
                        .widthIn(max = 640.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Level Section Banner
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = DeepPurple,
                        border = BorderStroke(1.5.dp, world.primaryAccent.copy(alpha = 0.55f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = world.primaryAccent
                            ) {
                                Text(
                                    text = level.code,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                    color = DeepPurpleDark,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (strings.isPersian) level.titleFa else level.titleEn,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                    color = WarmWhite
                                )
                                Text(
                                    text = if (strings.isPersian) level.descriptionFa else level.descriptionEn,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = WarmWhite.copy(alpha = 0.78f)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    level.missions.forEachIndexed { mIdx, mission ->
                        val completion = state.missionCompletions[mission.id]
                        val isCompleted = completion != null
                        val isUnlocked = mission.id in unlockedSet
                        val staggerStart = if ((lvlIndex + mIdx) % 2 == 0) Alignment.CenterStart else Alignment.CenterEnd

                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = if (mission.isBoss) Alignment.Center else staggerStart
                        ) {
                            MissionMapNodeCard(
                                mission = mission,
                                accentColor = world.primaryAccent,
                                isUnlocked = isUnlocked,
                                isCompleted = isCompleted,
                                stars = completion?.stars ?: 0,
                                onClick = { if (isUnlocked) onStartMission(mission.id) },
                                modifier = Modifier.fillMaxWidth(if (mission.isBoss) 1f else 0.88f)
                            )
                        }

                        if (mIdx < level.missions.lastIndex) {
                            ConnectorPathSegment(accentColor = world.primaryAccent)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ConnectorPathSegment(accentColor: Color) {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(26.dp)
    ) {
        drawLine(
            color = accentColor.copy(alpha = 0.55f),
            start = Offset(size.width / 2f, 0f),
            end = Offset(size.width / 2f, size.height),
            strokeWidth = 6f,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 10f), 0f)
        )
    }
}

@Composable
private fun MissionMapNodeCard(
    mission: MissionDef,
    accentColor: Color,
    isUnlocked: Boolean,
    isCompleted: Boolean,
    stars: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = LocalAreStrings.current
    val borderColor = when {
        mission.isBoss && isUnlocked -> CoralOrange
        isCompleted -> LimeGreen
        isUnlocked -> accentColor
        else -> WarmWhite.copy(alpha = 0.16f)
    }
    val cardBg = when {
        !isUnlocked -> DeepPurpleDark.copy(alpha = 0.7f)
        mission.isBoss -> BossSurfaceDark
        else -> DeepPurpleCard
    }

    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(24.dp))
            .clickable(enabled = isUnlocked) { onClick() }
            .testTag("mission_node_${mission.id}"),
        shape = RoundedCornerShape(24.dp),
        color = cardBg,
        border = BorderStroke(if (isUnlocked) 2.dp else 1.dp, borderColor),
        shadowElevation = if (isUnlocked) 8.dp else 0.dp
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = when {
                    !isUnlocked -> DeepPurple
                    isCompleted -> LimeGreen
                    mission.isBoss -> CoralOrange
                    else -> accentColor
                },
                modifier = Modifier.size(52.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = when {
                            !isUnlocked -> Icons.Rounded.Lock
                            isCompleted -> Icons.Rounded.Check
                            mission.isBoss -> Icons.Rounded.Whatshot
                            else -> Icons.Rounded.PlayArrow
                        },
                        contentDescription = null,
                        tint = if (isUnlocked) DeepPurpleDark else WarmWhite.copy(alpha = 0.5f),
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (mission.isBoss) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = CoralOrange
                        ) {
                            Text(
                                text = strings.bossTag,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                color = DeepPurpleDark,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                    }
                    Text(
                        text = if (strings.isPersian) mission.titleFa else mission.titleEn,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                        color = if (isUnlocked) WarmWhite else WarmWhite.copy(alpha = 0.48f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Rounded.Bolt,
                            contentDescription = null,
                            tint = if (isUnlocked) LimeGreen else WarmWhite.copy(alpha = 0.4f),
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "+${formatNumber(mission.xpReward, strings.isPersian)} ${strings.xpLabel}",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (isUnlocked) LimeGreen else WarmWhite.copy(alpha = 0.4f)
                        )
                    }

                    // Stars earned
                    if (isCompleted) {
                        Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                            repeat(3) { sIdx ->
                                Icon(
                                    Icons.Rounded.Star,
                                    contentDescription = null,
                                    tint = if (sIdx < stars) SunnyYellow else WarmWhite.copy(alpha = 0.25f),
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    } else if (!isUnlocked) {
                        Text(
                            text = strings.lockedLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = WarmWhite.copy(alpha = 0.45f)
                        )
                    }
                }
            }
        }
    }
}
