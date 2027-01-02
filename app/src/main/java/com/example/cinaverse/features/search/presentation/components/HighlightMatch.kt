package com.example.cinaverse.features.search.presentation.components

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import com.example.cinaverse.ui.theme.CineWhite

private val MatchStyle = SpanStyle(color = CineWhite, fontWeight = FontWeight.Bold)

/** Makes the first place where [query] appears in [title] bold. */
fun highlightMatch(title: String, query: String): AnnotatedString = buildAnnotatedString {
    append(title)
    val start = title.indexOf(query, ignoreCase = true)
    if (query.isNotEmpty() && start >= 0) {
        addStyle(MatchStyle, start, start + query.length)
    }
}
