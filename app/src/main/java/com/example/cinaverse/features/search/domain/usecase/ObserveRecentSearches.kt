package com.example.cinaverse.features.search.domain.usecase

import com.example.cinaverse.features.search.domain.repository.SearchRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveRecentSearches @Inject constructor(
    private val repository: SearchRepository
) {
    operator fun invoke(): Flow<List<String>> = repository.observeRecentSearches()
}
