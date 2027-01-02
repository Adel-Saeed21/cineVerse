package com.example.cinaverse.features.search

import com.example.cinaverse.features.search.presentation.components.highlightMatch
import org.junit.Assert.assertEquals
import org.junit.Test

class HighlightMatchTest {

    private fun boldText(title: String, query: String) =
        highlightMatch(title, query).spanStyles.map { title.substring(it.start, it.end) }

    @Test
    fun `ignores upper and lower case, also inside a word`() {
        assertEquals(listOf("Mer"), boldText("The Last Meridian", "mer"))
        assertEquals(listOf("mer"), boldText("Summer of Static", "MER"))
    }

    @Test
    fun `nothing is bold when the title does not contain the query`() {
        assertEquals(emptyList<String>(), boldText("Ashfall", "mer"))
        assertEquals(emptyList<String>(), boldText("Ashfall", ""))
    }
}
