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
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.AreCatalog
import com.example.localization.LocalAreStrings
import com.example.localization.formatNumber
import com.example.model.SkillId
import com.example.model.SkillWorld
import com.example.ui.components.GamePrimaryButton
import com.example.ui.components.backdropDrawableFor
import com.example.ui.components.skillIconFor
import com.example.ui.theme.DeepPurpleCard
import com.example.ui.theme.DeepPurpleDark
import com.example.ui.theme.LimeGreen
import com.example.ui.theme.WarmWhite
import com.example.viewmodel.AreUiState

@Composable
fun ExploreScreen(
    state: AreUiState,
    onlyMySkills: Boolean,
    onToggleSkill: (SkillId) -> Unit,
    onOpenWorld: (SkillId) -> Unit,
    onSwitchToExplore: () -> Unit,
    contentPadding: PaddingValues
) {
    val strings = LocalAreStrings.current
    val worlds = if (onlyMySkills) {
        AreCatalog.allWorlds.filter { it.id in state.selectedSkills }
    } else {
        AreCatalog.allWorlds
    }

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
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .fillMaxWidth()
            ) {
                Text(
                    text = if (onlyMySkills) strings.mySkillsTitle else strings.exploreTitle,
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = strings.exploreSubtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        if (worlds.isEmpty()) {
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
                        Text(
                            text = strings.noSkillsSelectedTitle,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = strings.noSkillsSelectedBody,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        GamePrimaryButton(
                            text = strings.pickSkillsAction,
                            onClick = onSwitchToExplore
                        )
                    }
                }
            }
        } else {
            items(worlds, key = { it.id.id }) { world ->
                ExploreWorldCard(
                    world = world,
                    isJoined = world.id in state.selectedSkills,
                    completedMissionIds = state.missionCompletions.keys,
                    onToggleJoin = { onToggleSkill(world.id) },
                    onEnterWorld = { onOpenWorld(world.id) }
                )
            }
        }
    }
}

@Composable
private fun ExploreWorldCard(
    world: SkillWorld,
    isJoined: Boolean,
    completedMissionIds: Set<String>,
    onToggleJoin: () -> Unit,
    onEnterWorld: () -> Unit
) {
    val strings = LocalAreStrings.current
    val totalMissions = world.levels.sumOf { it.missions.size }
    val doneMissions = world.levels.flatMap { it.missions }.count { it.id in completedMissionIds }

    Surface(
        modifier = Modifier
            .widthIn(max = 640.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(26.dp))
            .clickable { onEnterWorld() }
            .testTag("explore_world_${world.id.id}"),
        shape = RoundedCornerShape(26.dp),
        color = DeepPurpleCard,
        border = BorderStroke(
            width = if (isJoined) 2.5.dp else 1.5.dp,
            color = if (isJoined) LimeGreen else world.primaryAccent.copy(alpha = 0.5f)
        ),
        shadowElevation = 6.dp
    ) {
        Box {
            Image(
                painter = painterResource(id = backdropDrawableFor(world.backdropType)),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .matchParentSize()
                    .alpha(0.28f)
            )
            Column(modifier = Modifier.padding(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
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
                                    .size(24.dp)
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
                                text = if (strings.isPersian) world.worldNameFa else world.worldNameEn,
                                style = MaterialTheme.typography.labelMedium,
                                color = world.primaryAccent,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Surface(
                        shape = CircleShape,
                        color = DeepPurpleDark.copy(alpha = 0.78f)
                    ) {
                        Text(
                            text = "${formatNumber(doneMissions, strings.isPersian)}/${formatNumber(totalMissions, strings.isPersian)}",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = LimeGreen,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = if (strings.isPersian) world.taglineFa else world.taglineEn,
                    style = MaterialTheme.typography.bodyMedium,
                    color = WarmWhite.copy(alpha = 0.88f)
                )

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onToggleJoin,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.5.dp, if (isJoined) LimeGreen else WarmWhite.copy(alpha = 0.5f)),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = if (isJoined) LimeGreen else WarmWhite
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("toggle_skill_${world.id.id}")
                    ) {
                        Icon(
                            imageVector = if (isJoined) Icons.Rounded.Check else Icons.Rounded.Add,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (isJoined) strings.removeSkill else strings.addSkill,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Button(
                        onClick = onEnterWorld,
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = world.primaryAccent,
                            contentColor = DeepPurpleDark
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("enter_world_${world.id.id}")
                    ) {
                        Text(
                            text = strings.enterWorld,
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}
