package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.offset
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.localization.LocalAreStrings
import com.example.model.AreExpression
import com.example.ui.components.AreMascot
import com.example.ui.components.FloatingStarsBackdrop
import com.example.ui.components.GamePrimaryButton
import com.example.ui.theme.CoralOrange
import com.example.ui.theme.DeepPurple
import com.example.ui.theme.DeepPurpleCard
import com.example.ui.theme.DeepPurpleDark
import com.example.ui.theme.ElectricPurple
import com.example.ui.theme.LimeGreen
import com.example.ui.theme.LimeGreenDark
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.VazirmatnFontFamily
import com.example.ui.theme.WarmWhite
import kotlin.math.roundToInt

@Composable
fun IntroFlowScreen(
    isPersian: Boolean,
    onToggleLanguage: () -> Unit,
    onFinishIntro: () -> Unit
) {
    val strings = LocalAreStrings.current
    var step by remember { mutableIntStateOf(0) }

    Box(modifier = Modifier.fillMaxSize()) {
        FloatingStarsBackdrop(baseColor = DeepPurple, secondaryColor = DeepPurpleDark)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top bar: Language switch + Progress dots + Skip
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = DeepPurpleCard.copy(alpha = 0.85f),
                    border = BorderStroke(1.dp, ElectricPurple.copy(alpha = 0.5f)),
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable { onToggleLanguage() }
                        .testTag("intro_lang_toggle")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Rounded.Language,
                            contentDescription = strings.languageLabel,
                            tint = LimeGreen,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isPersian) "EN" else "فارسی",
                            style = MaterialTheme.typography.labelMedium,
                            color = WarmWhite
                        )
                    }
                }

                // 4-step indicator dots
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    repeat(4) { idx ->
                        val active = idx == step
                        Box(
                            modifier = Modifier
                                .height(10.dp)
                                .width(if (active) 26.dp else 10.dp)
                                .clip(CircleShape)
                                .background(if (active) LimeGreen else WarmWhite.copy(alpha = 0.25f))
                        )
                    }
                }

                TextButton(
                    onClick = onFinishIntro,
                    modifier = Modifier.testTag("intro_skip_button")
                ) {
                    Text(
                        text = strings.skip,
                        style = MaterialTheme.typography.labelLarge,
                        color = WarmWhite.copy(alpha = 0.8f)
                    )
                }
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .widthIn(max = 560.dp)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                AnimatedContent(
                    targetState = step,
                    transitionSpec = {
                        fadeIn(tween(300)) togetherWith fadeOut(tween(220))
                    },
                    label = "intro_step"
                ) { currentStep ->
                    when (currentStep) {
                        0 -> IntroAwakeningStep(onNext = { step = 1 })
                        1 -> IntroInvitationStep(onNext = { step = 2 })
                        2 -> IntroHowItWorksStep(onNext = { step = 3 })
                        else -> IntroPortalStep(onEnter = onFinishIntro)
                    }
                }
            }
        }
    }
}

@Composable
private fun IntroAwakeningStep(onNext: () -> Unit) {
    val strings = LocalAreStrings.current
    val tailProgress = remember { Animatable(0f) }
    val logoScale = remember { Animatable(0.6f) }

    LaunchedEffect(Unit) {
        tailProgress.animateTo(1f, animationSpec = tween(900, easing = FastOutSlowInEasing))
        logoScale.animateTo(1f, animationSpec = spring(dampingRatio = 0.48f, stiffness = 280f))
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .clickable { onNext() }
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(modifier = Modifier.height(12.dp))

        // Mysterious green tail slithering in + Peeking ARE
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(270.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val p = tailProgress.value
                val startX = -size.width * 0.1f
                val endX = size.width * (0.1f + 0.35f * p)
                val tailPath = Path().apply {
                    moveTo(startX, size.height * 0.78f)
                    cubicTo(
                        size.width * 0.15f, size.height * 0.50f,
                        size.width * 0.25f, size.height * 0.92f,
                        endX, size.height * 0.68f
                    )
                }
                drawPath(
                    path = tailPath,
                    color = LimeGreenDark,
                    style = Stroke(width = 34f, cap = StrokeCap.Round)
                )
                drawPath(
                    path = tailPath,
                    color = LimeGreen,
                    style = Stroke(width = 24f, cap = StrokeCap.Round)
                )
            }

            Box(
                modifier = Modifier.offset {
                    IntOffset(((1f - tailProgress.value) * 260f).roundToInt(), 0)
                }
            ) {
                AreMascot(
                    expression = AreExpression.PEEKING,
                    size = 195.dp
                )
            }
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            // Playful ARE Logo pill
            Surface(
                modifier = Modifier.scale(logoScale.value),
                shape = RoundedCornerShape(24.dp),
                color = LimeGreen,
                shadowElevation = 12.dp
            ) {
                Text(
                    text = "ARE",
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontSize = 44.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 3.sp
                    ),
                    color = DeepPurpleDark,
                    modifier = Modifier.padding(horizontal = 30.dp, vertical = 8.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = strings.tagline,
                style = MaterialTheme.typography.labelLarge,
                color = SunnyYellow
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = strings.intro1Headline,
                style = MaterialTheme.typography.displayMedium,
                color = WarmWhite,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = strings.intro1TapHint,
                style = MaterialTheme.typography.bodyMedium,
                color = WarmWhite.copy(alpha = 0.65f)
            )
        }

        GamePrimaryButton(
            text = strings.next,
            onClick = onNext,
            icon = Icons.AutoMirrored.Rounded.ArrowForward,
            modifier = Modifier.fillMaxWidth(),
            testTag = "intro_step1_next"
        )
    }
}

@Composable
private fun IntroInvitationStep(onNext: () -> Unit) {
    val strings = LocalAreStrings.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Showcase 3D Hero Illustration
        Surface(
            shape = RoundedCornerShape(32.dp),
            border = BorderStroke(3.dp, LimeGreen),
            shadowElevation = 16.dp,
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_are_mascot_hero),
                contentDescription = "ARE mascot holding glowing game controller",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = strings.intro2Headline,
                style = MaterialTheme.typography.displayMedium,
                color = LimeGreen,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = strings.intro2Subheadline,
                style = MaterialTheme.typography.bodyLarge,
                color = WarmWhite.copy(alpha = 0.9f),
                textAlign = TextAlign.Center
            )
            if (!strings.isPersian) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "«بیا یادگیری رو تبدیل به بازی کنیم!»",
                    style = MaterialTheme.typography.titleMedium.copy(fontFamily = VazirmatnFontFamily),
                    color = SunnyYellow,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        GamePrimaryButton(
            text = strings.letsGo,
            onClick = onNext,
            icon = Icons.Rounded.SportsEsports,
            modifier = Modifier.fillMaxWidth(),
            testTag = "intro_step2_lets_go"
        )
    }
}

@Composable
private fun IntroHowItWorksStep(onNext: () -> Unit) {
    val strings = LocalAreStrings.current
    var highlightedCard by remember { mutableIntStateOf(0) }

    val expression = when (highlightedCard) {
        0 -> AreExpression.THINKING
        1 -> AreExpression.GAMING
        else -> AreExpression.LEVEL_UP
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        AreMascot(
            expression = expression,
            size = 135.dp
        )

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            HowItWorksCard(
                number = strings.intro3Card1Num,
                title = strings.intro3Card1Title,
                desc = strings.intro3Card1Desc,
                accent = SkyBlue,
                selected = highlightedCard == 0,
                onClick = { highlightedCard = 0 }
            )
            HowItWorksCard(
                number = strings.intro3Card2Num,
                title = strings.intro3Card2Title,
                desc = strings.intro3Card2Desc,
                accent = LimeGreen,
                selected = highlightedCard == 1,
                onClick = { highlightedCard = 1 }
            )
            HowItWorksCard(
                number = strings.intro3Card3Num,
                title = strings.intro3Card3Title,
                desc = strings.intro3Card3Desc,
                accent = SunnyYellow,
                selected = highlightedCard == 2,
                onClick = { highlightedCard = 2 }
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        GamePrimaryButton(
            text = strings.next,
            onClick = onNext,
            icon = Icons.AutoMirrored.Rounded.ArrowForward,
            modifier = Modifier.fillMaxWidth(),
            testTag = "intro_step3_next"
        )
    }
}

@Composable
private fun HowItWorksCard(
    number: String,
    title: String,
    desc: String,
    accent: Color,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(22.dp),
        color = if (selected) DeepPurpleCard else DeepPurpleCard.copy(alpha = 0.65f),
        border = BorderStroke(if (selected) 2.5.dp else 1.dp, if (selected) accent else accent.copy(alpha = 0.3f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = accent
            ) {
                Text(
                    text = number,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                    color = DeepPurpleDark,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = WarmWhite
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = desc,
                    style = MaterialTheme.typography.bodyMedium,
                    color = WarmWhite.copy(alpha = 0.8f)
                )
            }
        }
    }
}

@Composable
private fun IntroPortalStep(onEnter: () -> Unit) {
    val strings = LocalAreStrings.current
    val infinite = rememberInfiniteTransition(label = "portal")
    val pulse by infinite.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(tween(1100), RepeatMode.Reverse),
        label = "portal_pulse"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        Box(
            modifier = Modifier.size(250.dp),
            contentAlignment = Alignment.Center
        ) {
            // Colorful glowing portal rings
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .scale(pulse)
            ) {
                val c = Offset(size.width / 2f, size.height / 2f)
                drawCircle(
                    brush = Brush.radialGradient(
                        listOf(LimeGreen.copy(alpha = 0.55f), ElectricPurple.copy(alpha = 0.45f), Color.Transparent)
                    ),
                    radius = size.minDimension * 0.48f,
                    center = c
                )
                drawCircle(
                    color = SunnyYellow.copy(alpha = 0.65f),
                    radius = size.minDimension * 0.40f,
                    center = c,
                    style = Stroke(width = 8f)
                )
                drawCircle(
                    color = SkyBlue.copy(alpha = 0.7f),
                    radius = size.minDimension * 0.34f,
                    center = c,
                    style = Stroke(width = 6f)
                )
            }

            AreMascot(
                expression = AreExpression.EXCITED,
                size = 180.dp
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = strings.intro4Headline,
                style = MaterialTheme.typography.displayMedium,
                color = WarmWhite,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = strings.intro4Subtitle,
                style = MaterialTheme.typography.bodyLarge,
                color = LimeGreen,
                textAlign = TextAlign.Center
            )
        }

        GamePrimaryButton(
            text = strings.enterAreWorld,
            onClick = onEnter,
            containerColor = SunnyYellow,
            contentColor = DeepPurpleDark,
            icon = Icons.Rounded.RocketLaunch,
            modifier = Modifier.fillMaxWidth(),
            testTag = "intro_enter_world_button"
        )
    }
}
