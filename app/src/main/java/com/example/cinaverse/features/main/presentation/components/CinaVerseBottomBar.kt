package com.example.cinaverse.features.main.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.ui.theme.CineNavBar
import com.example.cinaverse.ui.theme.CineNavBarBorder
import com.example.cinaverse.ui.theme.CineNavBarInactive
import com.example.cinaverse.ui.theme.CineRed
import com.example.cinaverse.ui.theme.CineWhite

private val BarShape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
private val IndicatorShape = RoundedCornerShape(bottomStart = 3.dp, bottomEnd = 3.dp)

@Composable
fun CinaVerseBottomBar(
    selectedItem: BottomNavItem,
    onItemClick: (BottomNavItem) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(BarShape)
            .background(CineNavBar)
            .border(1.dp, CineNavBarBorder, BarShape)
            .navigationBarsPadding()
            .height(68.dp)
            .selectableGroup()
    ) {
        BottomNavItem.entries.forEach { item ->
            BottomBarTab(
                item = item,
                selected = item == selectedItem,
                onClick = { onItemClick(item) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun BottomBarTab(
    item: BottomNavItem,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxHeight()
            .selectable(selected = selected, role = Role.Tab, onClick = onClick)
    ) {
        if (selected) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .size(width = 24.dp, height = 3.dp)
                    .background(CineRed, IndicatorShape)
            )
        }

        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = null, // The label below already names the tab.
                tint = if (selected) CineRed else CineNavBarInactive,
                modifier = Modifier.size(24.dp)
            )
            Text(
                text = item.label,
                color = if (selected) CineWhite else CineNavBarInactive,
                fontSize = 11.sp,
                lineHeight = 14.sp,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                maxLines = 1
            )
        }
    }
}

@Preview
@Composable
private fun CinaVerseBottomBarPreview() {
    CinaVerseBottomBar(selectedItem = BottomNavItem.Home, onItemClick = {})
}
