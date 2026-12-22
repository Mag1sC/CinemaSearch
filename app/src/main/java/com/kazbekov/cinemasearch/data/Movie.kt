package com.kazbekov.cinemasearch.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.util.UUID

@Parcelize
data class Movie(
    val id: UUID,
    val title: Int,
    val description: Int,
    val poster: Int,
    val posterDescription: Int
) : Parcelable
