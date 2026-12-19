package com.example.cinaverse.features.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cinaverse.features.home.presentation.componenets.HomeHeader
import com.example.cinaverse.features.home.presentation.componenets.SearchBar
import com.example.cinaverse.features.home.presentation.componenets.TopTrendCard
import com.example.cinaverse.ui.theme.CineBlack

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier
) {
    var searchQuery by remember {
        mutableStateOf("")
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CineBlack)
            .padding(horizontal = 24.dp)
            .padding(top = 24.dp),
        verticalArrangement = Arrangement.Top
    ) {
        HomeHeader(
            modifier = Modifier.fillMaxWidth(),
            onFavoriteClick = {
                // Navigate to Favorites
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        SearchBar(
            modifier = Modifier.fillMaxWidth(),
            query = searchQuery,
            onQueryChange = {
                searchQuery = it
            }
        )
        TopTrendCard()
    }
}
