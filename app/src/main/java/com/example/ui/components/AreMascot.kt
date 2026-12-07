package com.example.ui.components

import android.provider.Settings
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.model.AreAccessory
import com.example.model.AreEvolutionStage
import com.example.model.AreExpression
import com.example.ui.theme.CoralOrange
import com.example.ui.theme.CosmicViolet
import com.example.ui.theme.DeepPurple
import com.example.ui.theme.DeepPurpleDark
import com.example.ui.theme.ElectricPurple
import com.example.ui.theme.ElectricPurpleLight
import com.example.ui.theme.LimeGreen
import com.example.ui.theme.LimeGreenBright
import com.example.ui.theme.LimeGreenDark
import com.example.ui.theme.LimeGreenHighlight
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.WarmWhite
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun rememberReducedMotion(): Boolean {
    val context = LocalContext.current
    return remember(context) {
        try {
            Settings.Global.getFloat(
                context.contentResolver,
                Settings.Global.ANIMATOR_DURATION_SCALE,
                1f
            ) == 0f
        } catch (_: Exception) {
            false
        }
    }
}

@Composable
fun AreMascot(
    expression: AreExpression = AreExpression.IDLE,
    evolutionStage: AreEvolutionStage = AreEvolutionStage.ROOKIE_HOODIE,
    accessory: AreAccessory = AreAccessory.NONE,
    size: Dp = 140.dp,
    modifier: Modifier = Modifier,
    showController: Boolean = expression == AreExpression.GAMING
) {
    val reducedMotion = rememberReducedMotion()
    val infiniteTransition = rememberInfiniteTransition(label = "are_mascot_anim")

    val wavePhase = if (reducedMotion) {
        0f
    } else {
        infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = (2f * PI).toFloat(),
            animationSpec = infiniteRepeatable(
                animation = tween(2200, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "wave_phase"
        ).value
    }

    val bounce = if (reducedMotion) {
        0f
    } else {
        val amp = when (expression) {
            AreExpression.EXCITED, AreExpression.CELEBRATING, AreExpression.LEVEL_UP -> 1f
            AreExpression.GAMING, AreExpression.IDLE -> 0.35f
            else -> 0.2f
        }
        infiniteTransition.animateFloat(
            initialValue = -amp,
            targetValue = amp,
            animationSpec = infiniteRepeatable(
                animation = tween(
                    durationMillis = if (expression == AreExpression.CELEBRATING || expression == AreExpression.EXCITED) 420 else 1100,
                    easing = FastOutSlowInEasing
                ),
                repeatMode = RepeatMode.Reverse
            ),
            label = "bounce"
        ).value
    }

    val blinkPhase = if (reducedMotion) {
        1f
    } else {
        infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(3600, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "blink"
        ).value
    }

    val isBlinking = blinkPhase > 0.94f && expression != AreExpression.SURPRISED

    Box(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = "ARE mascot snake" },
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(size)) {
            val w = this.size.width
            val h = this.size.height
            val cx = w * 0.5f
            val cy = h * 0.52f + bounce * h * 0.035f

            // Level-up / Royal / Cosmic aura behind ARE
            if (expression == AreExpression.LEVEL_UP ||
                evolutionStage.requiredLevel >= AreEvolutionStage.ROYAL_CREATOR.requiredLevel
            ) {
                val auraRadius = w * 0.46f
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            SunnyYellow.copy(alpha = 0.42f),
                            LimeGreen.copy(alpha = 0.25f),
                            Color.Transparent
                        ),
                        center = Offset(cx, cy),
                        radius = auraRadius
                    ),
                    radius = auraRadius,
                    center = Offset(cx, cy)
                )
            }

            // Cosmic wings for Level 50 stage
            if (evolutionStage == AreEvolutionStage.COSMIC_LEGEND) {
                drawCosmicWings(cx, cy, w, h, wavePhase)
            }

            // Tail wagging from behind
            drawAreTail(cx, cy, w, h, wavePhase, evolutionStage)

            // Sneakers at base
            drawAreSneakers(cx, cy, w, h, bounce, evolutionStage)

            // Oversized Streetwear Hoodie Torso
            drawAreHoodie(cx, cy, w, h, evolutionStage, wavePhase)

            // Snake Head & Neck
            drawAreHead(
                cx = cx,
                cy = cy,
                w = w,
                h = h,
                expression = expression,
                isBlinking = isBlinking,
                wavePhase = wavePhase,
                evolutionStage = evolutionStage
            )

            // Accessories on head
            drawAreAccessory(cx, cy, w, h, accessory, evolutionStage)

            // Optional glowing controller prop
            if (showController) {
                drawControllerProp(cx, cy, w, h, bounce)
            }

            // Celebration / Level-up sparkles
            if (expression == AreExpression.CELEBRATING ||
                expression == AreExpression.LEVEL_UP ||
                expression == AreExpression.EXCITED
            ) {
                drawSparkles(cx, cy, w, h, wavePhase)
            }
        }
    }
}

private fun DrawScope.drawCosmicWings(
    cx: Float,
    cy: Float,
    w: Float,
    h: Float,
    wavePhase: Float
) {
    val flap = sin(wavePhase) * 6f
    for (dir in listOf(-1f, 1f)) {
        val wingPath = Path().apply {
            moveTo(cx + dir * w * 0.14f, cy + h * 0.04f)
            cubicTo(
                cx + dir * w * 0.44f, cy - h * 0.22f + flap,
                cx + dir * w * 0.48f, cy - h * 0.02f + flap,
                cx + dir * w * 0.34f, cy + h * 0.12f
            )
            cubicTo(
                cx + dir * w * 0.40f, cy + h * 0.18f,
                cx + dir * w * 0.22f, cy + h * 0.22f,
                cx + dir * w * 0.12f, cy + h * 0.14f
            )
            close()
        }
        drawPath(
            path = wingPath,
            brush = Brush.linearGradient(
                colors = listOf(SunnyYellow.copy(alpha = 0.9f), SkyBlue.copy(alpha = 0.7f))
            )
        )
    }
}

private fun DrawScope.drawAreTail(
    cx: Float,
    cy: Float,
    w: Float,
    h: Float,
    wavePhase: Float,
    evolutionStage: AreEvolutionStage
) {
    val wag = sin(wavePhase) * w * 0.05f
    val tailPath = Path().apply {
        moveTo(cx - w * 0.12f, cy + h * 0.24f)
        cubicTo(
            cx - w * 0.34f, cy + h * 0.28f,
            cx - w * 0.42f + wag, cy + h * 0.12f,
            cx - w * 0.30f + wag, cy + h * 0.02f
        )
    }
    val tailColor = if (evolutionStage == AreEvolutionStage.NEON_CYBER) LimeGreenBright else LimeGreen
    drawPath(
        path = tailPath,
        color = LimeGreenDark,
        style = Stroke(width = w * 0.11f, cap = StrokeCap.Round)
    )
    drawPath(
        path = tailPath,
        color = tailColor,
        style = Stroke(width = w * 0.085f, cap = StrokeCap.Round)
    )
}

private fun DrawScope.drawAreSneakers(
    cx: Float,
    cy: Float,
    w: Float,
    h: Float,
    bounce: Float,
    evolutionStage: AreEvolutionStage
) {
    val hasUpgradedKicks = evolutionStage.requiredLevel >= AreEvolutionStage.STREET_SNEAKERS.requiredLevel
    val soleColor = if (hasUpgradedKicks) SunnyYellow else WarmWhite
    val upperColor = if (hasUpgradedKicks) LimeGreenBright else LimeGreen

    for (dir in listOf(-1f, 1f)) {
        val sx = cx + dir * w * 0.12f
        val sy = cy + h * 0.31f - bounce * h * 0.015f
        // Sneaker body
        drawRoundRect(
            color = upperColor,
            topLeft = Offset(sx - w * 0.09f, sy - h * 0.045f),
            size = Size(w * 0.18f, h * 0.08f),
            cornerRadius = CornerRadius(w * 0.04f, w * 0.04f)
        )
        // Sneaker sole
        drawRoundRect(
            color = soleColor,
            topLeft = Offset(sx - w * 0.095f, sy + h * 0.015f),
            size = Size(w * 0.19f, h * 0.032f),
            cornerRadius = CornerRadius(w * 0.02f, w * 0.02f)
        )
        // Lace stripe
        drawLine(
            color = DeepPurpleDark,
            start = Offset(sx - w * 0.03f, sy - h * 0.02f),
            end = Offset(sx + w * 0.03f, sy - h * 0.02f),
            strokeWidth = w * 0.014f,
            cap = StrokeCap.Round
        )
    }
}

private fun DrawScope.drawAreHoodie(
    cx: Float,
    cy: Float,
    w: Float,
    h: Float,
    evolutionStage: AreEvolutionStage,
    wavePhase: Float
) {
    val hoodieBrush = when (evolutionStage) {
        AreEvolutionStage.NEON_CYBER -> Brush.verticalGradient(
            listOf(ElectricPurple, DeepPurpleDark)
        )
        AreEvolutionStage.ROYAL_CREATOR -> Brush.verticalGradient(
            listOf(ElectricPurpleLight, ElectricPurple)
        )
        AreEvolutionStage.COSMIC_LEGEND -> Brush.verticalGradient(
            listOf(ElectricPurple, CosmicViolet)
        )
        else -> Brush.verticalGradient(
            listOf(ElectricPurpleLight, ElectricPurple)
        )
    }

    // Hoodie body
    val bodyRectTop = cy + h * 0.02f
    drawRoundRect(
        brush = hoodieBrush,
        topLeft = Offset(cx - w * 0.24f, bodyRectTop),
        size = Size(w * 0.48f, h * 0.29f),
        cornerRadius = CornerRadius(w * 0.11f, w * 0.11f)
    )

    // Neon trim for Cyber/Legend
    if (evolutionStage.requiredLevel >= AreEvolutionStage.NEON_CYBER.requiredLevel) {
        drawRoundRect(
            color = LimeGreen,
            topLeft = Offset(cx - w * 0.24f, bodyRectTop),
            size = Size(w * 0.48f, h * 0.29f),
            cornerRadius = CornerRadius(w * 0.11f, w * 0.11f),
            style = Stroke(width = w * 0.016f)
        )
    }

    // Hood collar behind head
    drawCircle(
        color = DeepPurple,
        radius = w * 0.23f,
        center = Offset(cx, cy - h * 0.04f)
    )
    drawCircle(
        color = ElectricPurple,
        radius = w * 0.21f,
        center = Offset(cx, cy - h * 0.045f),
        style = Stroke(width = w * 0.035f)
    )

    // Kangaroo pocket
    drawRoundRect(
        color = DeepPurple.copy(alpha = 0.45f),
        topLeft = Offset(cx - w * 0.13f, cy + h * 0.16f),
        size = Size(w * 0.26f, h * 0.10f),
        cornerRadius = CornerRadius(w * 0.04f, w * 0.04f)
    )

    // Hoodie drawstrings swaying gently
    val sway = sin(wavePhase) * w * 0.012f
    for (dir in listOf(-1f, 1f)) {
        drawLine(
            color = WarmWhite,
            start = Offset(cx + dir * w * 0.055f, cy + h * 0.055f),
            end = Offset(cx + dir * w * 0.065f + sway, cy + h * 0.145f),
            strokeWidth = w * 0.016f,
            cap = StrokeCap.Round
        )
        drawCircle(
            color = LimeGreen,
            radius = w * 0.014f,
            center = Offset(cx + dir * w * 0.065f + sway, cy + h * 0.148f)
        )
    }
}

private fun DrawScope.drawAreHead(
    cx: Float,
    cy: Float,
    w: Float,
    h: Float,
    expression: AreExpression,
    isBlinking: Boolean,
    wavePhase: Float,
    evolutionStage: AreEvolutionStage
) {
    val headCy = cy - h * 0.09f
    // Neck
    drawRoundRect(
        color = LimeGreenDark,
        topLeft = Offset(cx - w * 0.09f, headCy + h * 0.06f),
        size = Size(w * 0.18f, h * 0.11f),
        cornerRadius = CornerRadius(w * 0.05f, w * 0.05f)
    )

    // Cheeky rounded snake head
    val headWidth = w * 0.38f
    val headHeight = h * 0.27f
    drawOval(
        brush = Brush.radialGradient(
            colors = listOf(LimeGreenBright, LimeGreen, LimeGreenDark),
            center = Offset(cx - w * 0.05f, headCy - h * 0.04f),
            radius = headWidth * 0.75f
        ),
        topLeft = Offset(cx - headWidth / 2f, headCy - headHeight / 2f),
        size = Size(headWidth, headHeight)
    )

    // Snout highlight
    drawOval(
        color = LimeGreenHighlight.copy(alpha = 0.55f),
        topLeft = Offset(cx - w * 0.13f, headCy + h * 0.005f),
        size = Size(w * 0.26f, h * 0.10f)
    )

    // Cute nostrils
    drawCircle(
        color = DeepPurpleDark.copy(alpha = 0.75f),
        radius = w * 0.011f,
        center = Offset(cx - w * 0.032f, headCy + h * 0.03f)
    )
    drawCircle(
        color = DeepPurpleDark.copy(alpha = 0.75f),
        radius = w * 0.011f,
        center = Offset(cx + w * 0.032f, headCy + h * 0.03f)
    )

    // Eyes
    val eyeY = headCy - h * 0.032f
    val eyeOffsetX = w * 0.088f
    val eyeRadius = if (expression == AreExpression.SURPRISED) w * 0.056f else w * 0.048f

    for (dir in listOf(-1f, 1f)) {
        val ex = cx + dir * eyeOffsetX
        if (isBlinking) {
            drawLine(
                color = DeepPurpleDark,
                start = Offset(ex - eyeRadius * 0.8f, eyeY),
                end = Offset(ex + eyeRadius * 0.8f, eyeY),
                strokeWidth = w * 0.018f,
                cap = StrokeCap.Round
            )
        } else if (expression == AreExpression.CELEBRATING || expression == AreExpression.EXCITED) {
            // Happy ^ ^ eyes
            val happyArc = Path().apply {
                moveTo(ex - eyeRadius * 0.8f, eyeY + eyeRadius * 0.2f)
                quadraticTo(ex, eyeY - eyeRadius * 0.9f, ex + eyeRadius * 0.8f, eyeY + eyeRadius * 0.2f)
            }
            drawPath(
                path = happyArc,
                color = DeepPurpleDark,
                style = Stroke(width = w * 0.022f, cap = StrokeCap.Round)
            )
        } else {
            // Sclera
            drawCircle(
                color = WarmWhite,
                radius = eyeRadius,
                center = Offset(ex, eyeY)
            )
            // Pupil offset based on expression
            val pupilDx = when (expression) {
                AreExpression.THINKING -> w * 0.014f
                AreExpression.PEEKING -> w * 0.012f
                else -> 0f
            }
            val pupilDy = when (expression) {
                AreExpression.THINKING -> -h * 0.018f
                else -> 0f
            }
            val pupilRadius = if (expression == AreExpression.SURPRISED) eyeRadius * 0.45f else eyeRadius * 0.58f
            drawCircle(
                color = DeepPurpleDark,
                radius = pupilRadius,
                center = Offset(ex + pupilDx, eyeY + pupilDy)
            )
            // Eye catchlight
            drawCircle(
                color = WarmWhite,
                radius = pupilRadius * 0.36f,
                center = Offset(ex + pupilDx - pupilRadius * 0.3f, eyeY + pupilDy - pupilRadius * 0.35f)
            )
        }

        // Expressive eyebrows
        val browRaise = when {
            dir > 0 && (expression == AreExpression.PEEKING || expression == AreExpression.THINKING || expression == AreExpression.IDLE) -> -h * 0.022f
            expression == AreExpression.SURPRISED -> -h * 0.025f
            expression == AreExpression.ENCOURAGING -> h * 0.005f
            else -> -h * 0.008f
        }
        drawLine(
            color = DeepPurpleDark,
            start = Offset(ex - eyeRadius * 0.7f, eyeY - eyeRadius * 1.15f + browRaise),
            end = Offset(ex + eyeRadius * 0.7f, eyeY - eyeRadius * 1.25f + browRaise),
            strokeWidth = w * 0.016f,
            cap = StrokeCap.Round
        )
    }

    // Mischievous smile / mouth
    val mouthY = headCy + h * 0.068f
    when (expression) {
        AreExpression.SURPRISED -> {
            drawOval(
                color = DeepPurpleDark,
                topLeft = Offset(cx - w * 0.03f, mouthY - h * 0.015f),
                size = Size(w * 0.06f, h * 0.045f)
            )
        }
        AreExpression.THINKING -> {
            drawLine(
                color = DeepPurpleDark,
                start = Offset(cx - w * 0.055f, mouthY),
                end = Offset(cx + w * 0.06f, mouthY - h * 0.012f),
                strokeWidth = w * 0.018f,
                cap = StrokeCap.Round
            )
        }
        else -> {
            val smilePath = Path().apply {
                moveTo(cx - w * 0.095f, mouthY - h * 0.01f)
                quadraticTo(cx, mouthY + h * 0.052f, cx + w * 0.10f, mouthY - h * 0.018f)
            }
            drawPath(
                path = smilePath,
                color = DeepPurpleDark,
                style = Stroke(width = w * 0.02f, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
            // Signature cute fang peek!
            val fang = Path().apply {
                moveTo(cx + w * 0.048f, mouthY + h * 0.008f)
                lineTo(cx + w * 0.062f, mouthY + h * 0.032f)
                lineTo(cx + w * 0.074f, mouthY + h * 0.004f)
                close()
            }
            drawPath(path = fang, color = WarmWhite)
        }
    }

    // Cyber/Legend glowing cheek mark
    if (evolutionStage.requiredLevel >= AreEvolutionStage.NEON_CYBER.requiredLevel) {
        drawCircle(
            color = SkyBlue.copy(alpha = 0.7f),
            radius = w * 0.016f,
            center = Offset(cx - w * 0.125f, headCy + h * 0.035f)
        )
        drawCircle(
            color = SkyBlue.copy(alpha = 0.7f),
            radius = w * 0.016f,
            center = Offset(cx + w * 0.125f, headCy + h * 0.035f)
        )
    }
}

private fun DrawScope.drawAreAccessory(
    cx: Float,
    cy: Float,
    w: Float,
    h: Float,
    accessory: AreAccessory,
    evolutionStage: AreEvolutionStage
) {
    val headCy = cy - h * 0.09f
    when (accessory) {
        AreAccessory.NONE -> Unit
        AreAccessory.STREET_CAP -> {
            // Backwards/tilted streetwear cap
            drawArc(
                color = CoralOrange,
                startAngle = 180f,
                sweepAngle = 180f,
                useCenter = true,
                topLeft = Offset(cx - w * 0.15f, headCy - h * 0.21f),
                size = Size(w * 0.30f, h * 0.16f)
            )
            // Visor tilted right
            drawRoundRect(
                color = SunnyYellow,
                topLeft = Offset(cx - w * 0.02f, headCy - h * 0.14f),
                size = Size(w * 0.22f, h * 0.034f),
                cornerRadius = CornerRadius(w * 0.02f, w * 0.02f)
            )
        }
        AreAccessory.NEON_SHADES -> {
            val eyeY = headCy - h * 0.04f
            for (dir in listOf(-1f, 1f)) {
                drawRoundRect(
                    color = DeepPurpleDark,
                    topLeft = Offset(cx + dir * w * 0.088f - w * 0.068f, eyeY - h * 0.035f),
                    size = Size(w * 0.136f, h * 0.075f),
                    cornerRadius = CornerRadius(w * 0.022f, w * 0.022f)
                )
                drawRoundRect(
                    color = SkyBlue,
                    topLeft = Offset(cx + dir * w * 0.088f - w * 0.068f, eyeY - h * 0.035f),
                    size = Size(w * 0.136f, h * 0.075f),
                    cornerRadius = CornerRadius(w * 0.022f, w * 0.022f),
                    style = Stroke(width = w * 0.012f)
                )
            }
            drawLine(
                color = SkyBlue,
                start = Offset(cx - w * 0.022f, eyeY - h * 0.01f),
                end = Offset(cx + w * 0.022f, eyeY - h * 0.01f),
                strokeWidth = w * 0.014f
            )
        }
        AreAccessory.STUDIO_HEADPHONES -> {
            drawArc(
                color = SunnyYellow,
                startAngle = 185f,
                sweepAngle = 170f,
                useCenter = false,
                topLeft = Offset(cx - w * 0.215f, headCy - h * 0.17f),
                size = Size(w * 0.43f, h * 0.24f),
                style = Stroke(width = w * 0.028f, cap = StrokeCap.Round)
            )
            for (dir in listOf(-1f, 1f)) {
                drawRoundRect(
                    color = CoralOrange,
                    topLeft = Offset(cx + dir * w * 0.195f - w * 0.03f, headCy - h * 0.075f),
                    size = Size(w * 0.06f, h * 0.11f),
                    cornerRadius = CornerRadius(w * 0.03f, w * 0.03f)
                )
            }
        }
        AreAccessory.CROWN -> {
            val crownPath = Path().apply {
                val base = headCy - h * 0.125f
                moveTo(cx - w * 0.10f, base)
                lineTo(cx - w * 0.115f, base - h * 0.09f)
                lineTo(cx - w * 0.04f, base - h * 0.04f)
                lineTo(cx, base - h * 0.115f)
                lineTo(cx + w * 0.04f, base - h * 0.04f)
                lineTo(cx + w * 0.115f, base - h * 0.09f)
                lineTo(cx + w * 0.10f, base)
                close()
            }
            drawPath(path = crownPath, color = SunnyYellow)
            drawPath(
                path = crownPath,
                color = CoralOrange,
                style = Stroke(width = w * 0.012f, join = StrokeJoin.Round)
            )
        }
    }

    // Cosmic Halo for Level 50
    if (evolutionStage == AreEvolutionStage.COSMIC_LEGEND) {
        drawOval(
            color = SunnyYellow,
            topLeft = Offset(cx - w * 0.14f, headCy - h * 0.25f),
            size = Size(w * 0.28f, h * 0.055f),
            style = Stroke(width = w * 0.016f)
        )
    }
}

private fun DrawScope.drawControllerProp(
    cx: Float,
    cy: Float,
    w: Float,
    h: Float,
    bounce: Float
) {
    val py = cy + h * 0.14f - bounce * h * 0.01f
    // Glow
    drawOval(
        color = SkyBlue.copy(alpha = 0.35f),
        topLeft = Offset(cx - w * 0.18f, py - h * 0.06f),
        size = Size(w * 0.36f, h * 0.16f)
    )
    // Controller body
    drawRoundRect(
        color = DeepPurpleDark,
        topLeft = Offset(cx - w * 0.14f, py - h * 0.03f),
        size = Size(w * 0.28f, h * 0.11f),
        cornerRadius = CornerRadius(w * 0.05f, w * 0.05f)
    )
    drawRoundRect(
        color = LimeGreen,
        topLeft = Offset(cx - w * 0.14f, py - h * 0.03f),
        size = Size(w * 0.28f, h * 0.11f),
        cornerRadius = CornerRadius(w * 0.05f, w * 0.05f),
        style = Stroke(width = w * 0.012f)
    )
    // D-pad & AB buttons
    drawCircle(color = WarmWhite, radius = w * 0.018f, center = Offset(cx - w * 0.07f, py + h * 0.025f))
    drawCircle(color = SunnyYellow, radius = w * 0.013f, center = Offset(cx + w * 0.06f, py + h * 0.015f))
    drawCircle(color = CoralOrange, radius = w * 0.013f, center = Offset(cx + w * 0.09f, py + h * 0.035f))
}

private fun DrawScope.drawSparkles(
    cx: Float,
    cy: Float,
    w: Float,
    h: Float,
    wavePhase: Float
) {
    val colors = listOf(SunnyYellow, LimeGreenBright, SkyBlue, CoralOrange)
    for (i in 0 until 6) {
        val angle = wavePhase + i * (PI / 3f).toFloat()
        val dist = w * (0.39f + 0.04f * sin(wavePhase * 2f + i))
        val sx = cx + cos(angle) * dist
        val sy = cy - h * 0.05f + sin(angle) * dist * 0.85f
        val r = w * 0.022f
        rotate(degrees = angle * 57f, pivot = Offset(sx, sy)) {
            drawRoundRect(
                color = colors[i % colors.size],
                topLeft = Offset(sx - r, sy - r * 0.35f),
                size = Size(r * 2f, r * 0.7f),
                cornerRadius = CornerRadius(r, r)
            )
            drawRoundRect(
                color = colors[i % colors.size],
                topLeft = Offset(sx - r * 0.35f, sy - r),
                size = Size(r * 0.7f, r * 2f),
                cornerRadius = CornerRadius(r, r)
            )
        }
    }
}
