package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.CoralOrange
import com.example.ui.theme.DeepPurple
import com.example.ui.theme.DeepPurpleDark
import com.example.ui.theme.ElectricPurple
import com.example.ui.theme.LimeGreen
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.WarmWhite
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun FloatingStarsBackdrop(
    modifier: Modifier = Modifier,
    baseColor: Color = DeepPurple,
    secondaryColor: Color = DeepPurpleDark
) {
    val reducedMotion = rememberReducedMotion()
    val infinite = rememberInfiniteTransition(label = "stars_bg")
    val drift = if (reducedMotion) 0f else infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(8000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "drift"
    ).value

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(baseColor, secondaryColor))
            )
    ) {
        val starColors = listOf(
            SunnyYellow.copy(alpha = 0.55f),
            LimeGreen.copy(alpha = 0.45f),
            SkyBlue.copy(alpha = 0.40f),
            CoralOrange.copy(alpha = 0.40f)
        )
        val positions = listOf(
            0.12f to 0.14f, 0.85f to 0.10f, 0.25f to 0.34f, 0.78f to 0.28f,
            0.10f to 0.62f, 0.90f to 0.54f, 0.32f to 0.78f, 0.72f to 0.82f,
            0.50f to 0.20f, 0.55f to 0.68f
        )
        positions.forEachIndexed { idx, (px, py) ->
            val dx = sin(drift + idx) * 10f
            val dy = cos(drift + idx * 0.7f) * 12f
            val center = Offset(size.width * px + dx, size.height * py + dy)
            val radius = (6f + (idx % 3) * 4f)
            drawCircle(
                color = starColors[idx % starColors.size],
                radius = radius,
                center = center
            )
        }
    }
}

@Composable
fun ConfettiBurstOverlay(
    visible: Boolean,
    modifier: Modifier = Modifier
) {
    if (!visible) return
    val reducedMotion = rememberReducedMotion()
    val infinite = rememberInfiniteTransition(label = "confetti")
    val progress = if (reducedMotion) 0.4f else infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "confetti_progress"
    ).value

    Canvas(modifier = modifier.fillMaxSize()) {
        val colors = listOf(LimeGreen, SunnyYellow, CoralOrange, SkyBlue, ElectricPurple)
        for (i in 0 until 28) {
            val seedX = ((i * 73) % 100) / 100f
            val fallY = ((progress + (i * 0.13f)) % 1f) * size.height
            val swayX = sin(progress * 6.28f + i) * 24f
            drawCircle(
                color = colors[i % colors.size].copy(alpha = 0.88f),
                radius = 5f + (i % 4) * 2.5f,
                center = Offset(size.width * seedX + swayX, fallY)
            )
        }
    }
}

@Composable
fun AreSpeechBubble(
    text: String,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surfaceVariant,
    contentColor: Color = MaterialTheme.colorScheme.onSurface
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(22.dp),
        color = containerColor,
        border = BorderStroke(2.dp, LimeGreen.copy(alpha = 0.65f)),
        shadowElevation = 6.dp
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
            color = contentColor,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
        )
    }
}

@Composable
fun GamePrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    containerColor: Color = LimeGreen,
    contentColor: Color = DeepPurpleDark,
    icon: ImageVector? = null,
    testTag: String = ""
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .height(56.dp)
            .then(if (testTag.isNotEmpty()) Modifier.testTag(testTag) else Modifier),
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContainerColor = containerColor.copy(alpha = 0.4f),
            disabledContentColor = contentColor.copy(alpha = 0.5f)
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 6.dp,
            pressedElevation = 1.dp
        ),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp)
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
        }
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun XpProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    trackColor: Color = DeepPurpleDark.copy(alpha = 0.45f),
    fillColor: Color = LimeGreen,
    heightDp: Int = 12
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = spring(dampingRatio = 0.72f),
        label = "xp_bar"
    )
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(heightDp.dp)
            .clip(CircleShape)
            .background(trackColor)
            .border(1.dp, WarmWhite.copy(alpha = 0.14f), CircleShape)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(animatedProgress.coerceAtLeast(0.03f))
                .height(heightDp.dp)
                .clip(CircleShape)
                .background(
                    Brush.horizontalGradient(
                        listOf(fillColor, SunnyYellow)
                    )
                )
        )
    }
}

data class NavTabItem(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector,
    val testTag: String
)

@Composable
fun AreBottomNavBar(
    items: List<NavTabItem>,
    currentRoute: String,
    onSelect: (String) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.navigationBars)
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .shadow(14.dp, RoundedCornerShape(28.dp)),
        shape = RoundedCornerShape(28.dp),
        color = DeepPurpleDark,
        border = BorderStroke(1.5.dp, ElectricPurple.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { item ->
                val selected = currentRoute == item.route
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (selected) LimeGreen else Color.Transparent)
                        .clickable { onSelect(item.route) }
                        .padding(vertical = 8.dp, horizontal = 4.dp)
                        .testTag(item.testTag),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = if (selected) item.selectedIcon else item.icon,
                        contentDescription = item.label,
                        tint = if (selected) DeepPurpleDark else WarmWhite.copy(alpha = 0.78f),
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = item.label,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.ExtraBold
                        ),
                        color = if (selected) DeepPurpleDark else WarmWhite.copy(alpha = 0.78f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}
