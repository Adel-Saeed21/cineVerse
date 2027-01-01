package com.example.cinaverse.core.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.ui.theme.CineWhite

@Composable
fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    onSeeAllClick: (() -> Unit)? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            color = CineWhite,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        if (onSeeAllClick != null) {
            Text(
                text = "See all",
                color = Color(0xFFA0A0A0),
                fontSize = 13.sp,
                modifier = Modifier
                    .clickable(onClick = onSeeAllClick)
                    .padding(4.dp)
            )
        }
    }
}
