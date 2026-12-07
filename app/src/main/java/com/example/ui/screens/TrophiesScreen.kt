package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.AreCatalog
import com.example.localization.LocalAreStrings
import com.example.localization.formatNumber
import com.example.model.AreAccessory
import com.example.model.AreEvolutionStage
import com.example.model.AreExpression
import com.example.ui.components.AreMascot
import com.example.ui.theme.DeepPurpleCard
import com.example.ui.theme.DeepPurpleDark
import com.example.ui.theme.ElectricPurple
import com.example.ui.theme.LimeGreen
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.WarmWhite
import com.example.viewmodel.AreUiState

@Composable
fun TrophiesScreen(
    state: AreUiState,
    contentPadding: PaddingValues
) {
    val strings = LocalAreStrings.current
    val accessory = AreAccessory.fromId(state.profile.selectedAccessoryId)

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
        item {
            Column(
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .fillMaxWidth()
            ) {
                Text(
                    text = strings.trophiesTitle,
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }

        // Evolution Path Carousel
        item {
            Column(
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .fillMaxWidth()
            ) {
                Text(
                    text = strings.evolutionPathTitle,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(10.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(AreEvolutionStage.entries) { stage ->
                        val unlocked = state.level >= stage.requiredLevel
                        Surface(
                            modifier = Modifier
                                .width(168.dp)
                                .alpha(if (unlocked) 1f else 0.65f),
                            shape = RoundedCornerShape(24.dp),
                            color = DeepPurpleCard,
                            border = BorderStroke(
                                2.dp,
                                if (unlocked) LimeGreen else ElectricPurple.copy(alpha = 0.35f)
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                AreMascot(
                                    expression = if (unlocked) AreExpression.EXCITED else AreExpression.IDLE,
                                    evolutionStage = stage,
                                    accessory = accessory,
                                    size = 96.dp
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Surface(
                                    shape = CircleShape,
                                    color = if (unlocked) LimeGreen else DeepPurpleDark
                                ) {
                                    Text(
                                        text = "${strings.levelLabel} ${formatNumber(stage.requiredLevel, strings.isPersian)}",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.ExtraBold),
                                        color = if (unlocked) DeepPurpleDark else WarmWhite,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = if (strings.isPersian) stage.titleFa else stage.titleEn,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                    color = WarmWhite,
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = if (strings.isPersian) stage.subtitleFa else stage.subtitleEn,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = WarmWhite.copy(alpha = 0.72f),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }
        }

        // Collectible Achievement Badges
        item {
            Text(
                text = strings.badgesTitle,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .fillMaxWidth()
            )
        }

        items(AreCatalog.achievements, key = { it.id }) { badge ->
            val unlocked = badge.id in state.unlockedAchievements
            Surface(
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .fillMaxWidth()
                    .alpha(if (unlocked) 1f else 0.72f),
                shape = RoundedCornerShape(22.dp),
                color = DeepPurpleCard,
                border = BorderStroke(
                    width = if (unlocked) 2.dp else 1.dp,
                    color = if (unlocked) badge.badgeColor else WarmWhite.copy(alpha = 0.2f)
                )
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = if (unlocked) badge.badgeColor else DeepPurpleDark,
                        modifier = Modifier.size(54.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (unlocked) Icons.Rounded.EmojiEvents else Icons.Rounded.Lock,
                                contentDescription = null,
                                tint = if (unlocked) DeepPurpleDark else WarmWhite.copy(alpha = 0.5f),
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = if (strings.isPersian) badge.titleFa else badge.titleEn,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = WarmWhite
                            )
                            if (unlocked) {
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    Icons.Rounded.Verified,
                                    contentDescription = strings.unlockedLabel,
                                    tint = LimeGreen,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = if (strings.isPersian) badge.descriptionFa else badge.descriptionEn,
                            style = MaterialTheme.typography.bodyMedium,
                            color = WarmWhite.copy(alpha = 0.78f)
                        )
                    }

                    Surface(
                        shape = CircleShape,
                        color = DeepPurpleDark
                    ) {
                        Text(
                            text = "+${formatNumber(badge.xpBonus, strings.isPersian)}",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.ExtraBold),
                            color = SunnyYellow,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }
    }
}
