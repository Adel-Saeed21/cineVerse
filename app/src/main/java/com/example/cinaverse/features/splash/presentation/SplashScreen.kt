package com.example.cinaverse.features.splash.presentation

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.R
import com.example.cinaverse.ui.theme.CineRed
import com.example.cinaverse.ui.theme.CineSplashBackground
import com.example.cinaverse.ui.theme.CineTextHint
import com.example.cinaverse.ui.theme.CineTextSecondary
import com.example.cinaverse.ui.theme.CineWhite
import kotlinx.coroutines.async
import kotlinx.coroutines.delay

private const val SPLASH_HOLD_MILLIS = 900L

@Composable
fun SplashScreen(
    onSplashFinished: () -> Unit,
    modifier: Modifier = Modifier
) {
    val currentOnFinished by rememberUpdatedState(onSplashFinished)

    val logoScale = remember { Animatable(0.6f) }
    val logoRotation = remember { Animatable(-90f) }
    val textAlpha = remember { Animatable(0f) }
    val textOffset = remember { Animatable(24f) }

    LaunchedEffect(Unit) {
        val scale = async {
            logoScale.animateTo(
                1f,
                spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow)
            )
        }
        val rotation = async {
            logoRotation.animateTo(0f, tween(700, easing = FastOutSlowInEasing))
        }
        delay(SPLASH_HOLD_MILLIS)
        val alpha = async { textAlpha.animateTo(1f, tween(500)) }
        textOffset.animateTo(0f, tween(500, easing = FastOutSlowInEasing))
        scale.await(); rotation.await(); alpha.await()
        delay(SPLASH_HOLD_MILLIS)
        currentOnFinished()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(CineSplashBackground),
        contentAlignment = Alignment.Center
    ) {
        RedGlow()
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.ic_cinaverse_logo),
                contentDescription = "CinaVerse logo",
                modifier = Modifier
                    .size(120.dp)
                    .scale(logoScale.value)
                    .graphicsLayer { rotationZ = logoRotation.value }
            )
            Spacer(modifier = Modifier.height(28.dp))
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .alpha(textAlpha.value)
                    .graphicsLayer { translationY = textOffset.value.dp.toPx() }
            ) {
                CinaVerseWordmark()
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Your universe of movies",
                    color = CineTextSecondary,
                    fontSize = 14.sp,
                    letterSpacing = 1.sp
                )
            }
        }
        Text(
            text = "Powered by TMDB",
            color = CineTextHint,
            fontSize = 12.sp,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 24.dp)
                .alpha(textAlpha.value)
        )
    }
}

@Composable
fun CinaVerseWordmark(modifier: Modifier = Modifier, fontSize: Int = 36) {
    Text(
        text = buildAnnotatedString {
            withStyle(SpanStyle(color = CineWhite)) { append("Cina") }
            withStyle(SpanStyle(color = CineRed)) { append("Verse") }
        },
        modifier = modifier,
        fontSize = fontSize.sp,
        fontWeight = FontWeight.ExtraBold,
        letterSpacing = 1.5.sp
    )
}

@Composable
private fun RedGlow() {
    val pulse by rememberInfiniteTransition(label = "glow").animateFloat(
        initialValue = 0.18f,
        targetValue = 0.32f,
        animationSpec = infiniteRepeatable(tween(1400), RepeatMode.Reverse),
        label = "glowAlpha"
    )
    Box(
        modifier = Modifier
            .size(360.dp)
            .background(
                Brush.radialGradient(
                    listOf(CineRed.copy(alpha = pulse), CineSplashBackground.copy(alpha = 0f))
                )
            )
    )
}

@Preview(showSystemUi = true)
@Composable
private fun SplashScreenPreview() {
    SplashScreen(onSplashFinished = {})
}
