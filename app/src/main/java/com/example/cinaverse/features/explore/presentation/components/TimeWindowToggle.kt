package com.example.cinaverse.features.explore.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.features.home.domain.enums.TimeWindow
import com.example.cinaverse.ui.theme.CineBlack
import com.example.cinaverse.ui.theme.CineTextSecondary
import com.example.cinaverse.ui.theme.CineWhite

private val ToggleBorder = Color(0xFF2E2E2E)

/** Today | This Week */
@Composable
fun TimeWindowToggle(
    selected: TimeWindow,
    onSelect: (TimeWindow) -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(8.dp)
    Row(
        modifier = modifier.selectableGroup(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TimeWindow.entries.forEach { timeWindow ->
            val isSelected = timeWindow == selected
            Text(
                text = when (timeWindow) {
                    TimeWindow.DAY -> "Today"
                    TimeWindow.WEEK -> "This Week"
                },
                color = if (isSelected) CineBlack else CineTextSecondary,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .clip(shape)
                    .background(if (isSelected) CineWhite else Color.Transparent)
                    .border(1.dp, if (isSelected) CineWhite else ToggleBorder, shape)
                    .selectable(
                        selected = isSelected,
                        role = Role.Tab,
                        onClick = { onSelect(timeWindow) }
                    )
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            )
        }
    }
}

@Preview
@Composable
private fun TimeWindowTogglePreview() {
    TimeWindowToggle(selected = TimeWindow.DAY, onSelect = {})
}
