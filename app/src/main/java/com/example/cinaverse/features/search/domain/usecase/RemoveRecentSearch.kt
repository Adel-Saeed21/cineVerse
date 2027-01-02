package com.example.cinaverse.features.search.domain.usecase

import com.example.cinaverse.features.search.domain.repository.SearchRepository
import javax.inject.Inject

class RemoveRecentSearch @Inject constructor(
    private val repository: SearchRepository
) {
    suspend operator fun invoke(query: String) = repository.removeRecentSearch(query)
}
