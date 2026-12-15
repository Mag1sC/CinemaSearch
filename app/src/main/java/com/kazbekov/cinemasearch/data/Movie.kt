package com.kazbekov.cinemasearch.data

import java.util.UUID

data class Movie(
    val id: UUID,
    val title: Int,
    val description: Int,
    val poster: Int,
    val posterDescription: Int
)
