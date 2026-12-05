package com.example.cinaverse.features.welcome.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.R
import com.example.cinaverse.ui.theme.CineBlack
import com.example.cinaverse.ui.theme.CineRed
import com.example.cinaverse.ui.theme.CineTextHint
import com.example.cinaverse.ui.theme.CineTextSecondary
import com.example.cinaverse.ui.theme.CineWhite


@Composable
fun WelcomeScreen(
    onGetStartedClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(CineBlack)
    ) {
        WelcomeBackground()
        WelcomeContent(onGetStartedClick = onGetStartedClick)
    }
}


@Composable
private fun WelcomeBackground(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize()) {
        BackgroundImage()
        BottomGradientOverlay()
    }
}

@Composable
private fun BackgroundImage(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(id = R.drawable.cinaverse),
        contentDescription = null,
        modifier = modifier.fillMaxSize(),
        contentScale = ContentScale.Crop
    )
}

@Composable
private fun BottomGradientOverlay(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    0.0f to Color.Transparent,
                    0.45f to Color.Transparent,
                    0.75f to CineBlack.copy(alpha = 0.85f),
                    1.0f to CineBlack
                )
            )
    )
}


@Composable
private fun WelcomeContent(
    onGetStartedClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.Bottom
    ) {
        WelcomeTitle()
        Spacer(modifier = Modifier.height(12.dp))
        WelcomeSubtitle()
        Spacer(modifier = Modifier.height(28.dp))
        GetStartedButton(onClick = onGetStartedClick)
        Spacer(modifier = Modifier.height(16.dp))
        TmdbAttribution()
    }
}

@Composable
private fun WelcomeTitle(modifier: Modifier = Modifier) {
    Text(
        text = "Discover Your Next\nFavorite Movie",
        modifier = modifier,
        color = CineWhite,
        fontSize = 32.sp,
        lineHeight = 36.sp,
        fontWeight = FontWeight.ExtraBold
    )
}

@Composable
private fun WelcomeSubtitle(modifier: Modifier = Modifier) {
    Text(
        text = "Trending hits, all-time classics and what's coming soon — " +
                "with cast, trailers and ratings in one place.",
        modifier = modifier,
        color = CineTextSecondary,
        fontSize = 14.sp,
        lineHeight = 20.sp
    )
}

@Composable
private fun GetStartedButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = CineRed,
            contentColor = CineWhite
        )
    ) {
        Text(
            text = "Get Started",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = "→", fontSize = 18.sp)
    }
}

@Composable
private fun TmdbAttribution(modifier: Modifier = Modifier) {
    Text(
        text = "Movie and TV data provided by TMDB",
        modifier = modifier.fillMaxWidth(),
        textAlign = TextAlign.Center,
        color = CineTextHint,
        fontSize = 12.sp
    )
}

@Preview(showSystemUi = true)
@Composable
private fun WelcomeScreenPreview() {
    WelcomeScreen()
}