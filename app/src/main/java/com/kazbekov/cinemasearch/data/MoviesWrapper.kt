package com.kazbekov.cinemasearch.data

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class MoviesWrapper(
    val movies: List<Movie>
) : Parcelable
