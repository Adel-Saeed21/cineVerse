package com.example.cinaverse.features.home.presentation.componenets

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinaverse.ui.theme.CineWhite

data class TopRatedItemUi(
    val id: Int,
    val title: String,
    val subtitle: String,
    val votes: String,
    val rating: Double,
    @DrawableRes val imageRes: Int
)

@Composable
fun TopRatedList(
    items: List<TopRatedItemUi>,
    onItemClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(16.dp)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Color(0xFF151515))
            .border(1.dp, Color(0xFF222222), shape)
    ) {
        items.forEachIndexed { index, item ->
            if (index > 0) HorizontalDivider(color = Color(0xFF222222))
            TopRatedRow(item = item, onClick = { onItemClick(item.id) })
        }
    }
}

@Composable
private fun TopRatedRow(item: TopRatedItemUi, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Image(
            painter = painterResource(id = item.imageRes),
            contentDescription = item.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(width = 60.dp, height = 90.dp)
                .clip(RoundedCornerShape(8.dp))
        )

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = item.title,
                color = CineWhite,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(text = item.subtitle, color = Color(0xFFA0A0A0), fontSize = 12.sp)
            Text(text = item.votes, color = Color(0xFF8A8A8A), fontSize = 12.sp)
        }

        RatingBox(rating = item.rating)
    }
}

@Composable
private fun RatingBox(rating: Double) {
    val shape = RoundedCornerShape(10.dp)
    Column(
        modifier = Modifier
            .background(Color(0xFF0C0C0C), shape)
            .border(1.dp, Color(0xFF262626), shape)
            .padding(horizontal = 10.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Filled.Star,
            contentDescription = null,
            tint = Color(0xFFF5B70A),
            modifier = Modifier.size(12.dp)
        )
        Text(
            text = rating.toString(),
            color = CineWhite,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        )
    }
}