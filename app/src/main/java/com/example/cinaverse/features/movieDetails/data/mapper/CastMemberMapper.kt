package com.example.cinaverse.features.movieDetails.data.mapper

import com.example.cinaverse.features.movieDetails.data.model.CastMemberDto
import com.example.cinaverse.features.movieDetails.domain.model.CastMember

fun CastMemberDto.toDomain(): CastMember = CastMember(
    creditId = creditId,
    name = name,
    character = character.orEmpty(),
    profilePath = profilePath
)
