package com.example.cinaverse.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.ui.theme.CineRed
import com.example.cinaverse.ui.theme.CineTextSecondary
import com.example.cinaverse.ui.theme.CineWhite
import com.example.cinaverse.ui.theme.CondensedFont

/** Fills a screen that has nothing to list: a picture, a title, a short text and buttons. */
@Composable
fun StateMessage(
    title: String,
    message: String,
    modifier: Modifier = Modifier,
    picture: @Composable () -> Unit,
    actions: @Composable ColumnScope.() -> Unit = {}
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        picture()
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = title,
            color = CineWhite,
            fontFamily = CondensedFont,
            fontWeight = FontWeight.Bold,
            fontSize = 26.sp,
            lineHeight = 32.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = message,
            color = CineTextSecondary,
            fontSize = 14.sp,
            lineHeight = 21.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.widthIn(max = 280.dp)
        )
        actions()
    }
}

@Composable
fun StateIcon(
    icon: ImageVector,
    modifier: Modifier = Modifier,
    background: Color = Color(0xFF151515),
    border: Color = Color(0xFF2E2E2E)
) {
    Box(
        modifier = modifier
            .size(92.dp)
            .background(background, CircleShape)
            .border(1.dp, border, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = CineRed,
            modifier = Modifier.size(38.dp)
        )
    }
}

@Composable
fun StatePrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = CineRed, contentColor = CineWhite),
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp)
    ) {
        if (icon != null) {
            Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.size(8.dp))
        }
        Text(text = text, fontSize = 14.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun StateTextButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    TextButton(onClick = onClick, modifier = modifier) {
        Text(text = text, color = CineWhite, fontSize = 13.sp, fontWeight = FontWeight.Bold)
    }
}

/** For a screen that could not load anything. For one failed section, use [SectionError]. */
@Composable
fun LoadErrorState(
    message: String,
    onRetry: () -> Unit,
    onWatchlistClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    StateMessage(
        title = "Couldn't load movies",
        message = message,
        modifier = modifier,
        picture = {
            StateIcon(
                icon = Icons.Filled.WifiOff,
                background = CineRed.copy(alpha = 0.1f),
                border = CineRed.copy(alpha = 0.35f)
            )
        }
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        StatePrimaryButton(text = "Retry", icon = Icons.Filled.Refresh, onClick = onRetry)
        Spacer(modifier = Modifier.height(8.dp))
        StateTextButton(text = "Open my watchlist (works offline)", onClick = onWatchlistClick)
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF000000, widthDp = 340)
@Composable
private fun LoadErrorStatePreview() {
    LoadErrorState(
        message = "Check your internet connection and try again",
        onRetry = {},
        onWatchlistClick = {}
    )
}
