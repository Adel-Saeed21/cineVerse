package com.example.cinaverse.features.movieDetails.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.core.ui.components.SectionHeader
import com.example.cinaverse.ui.theme.CineRed
import com.example.cinaverse.ui.theme.CineTextSecondary

private const val COLLAPSED_LINES = 3

@Composable
fun OverviewSection(overview: String, modifier: Modifier = Modifier) {
    var isExpanded by rememberSaveable { mutableStateOf(false) }
    var isExpandable by rememberSaveable { mutableStateOf(false) }

    Column(modifier = modifier) {
        SectionHeader(title = "Overview")
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = overview,
            color = CineTextSecondary,
            fontSize = 14.sp,
            lineHeight = 22.sp,
            maxLines = if (isExpanded) Int.MAX_VALUE else COLLAPSED_LINES,
            overflow = TextOverflow.Ellipsis,
            onTextLayout = { if (!isExpanded) isExpandable = it.hasVisualOverflow }
        )
        // Short overviews already fit, so there is nothing more to read.
        if (isExpandable) {
            Text(
                text = if (isExpanded) "Read less" else "Read more",
                color = CineRed,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier
                    .clickable { isExpanded = !isExpanded }
                    .padding(vertical = 6.dp)
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF000000, widthDp = 360)
@Composable
private fun OverviewSectionPreview() {
    OverviewSection(
        overview = "Twelve years after Earth lost contact with its last deep-space colony, " +
            "pilot Elena Voss volunteers for a one-way mission to the edge of the known " +
            "system, where a signal has started repeating her own name."
    )
}
