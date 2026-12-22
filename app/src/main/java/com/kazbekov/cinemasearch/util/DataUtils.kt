package com.kazbekov.cinemasearch.util

import com.kazbekov.cinemasearch.R
import com.kazbekov.cinemasearch.data.Movie
import java.util.UUID

/**
 * Утилитарный метод. Возвращает заготовленный набор фильмов.
 * Каждый вызов возвращает перемешанный набор
 * */
fun getMoviesSample() =
    listOf(
        Movie(
            UUID.randomUUID(),
            R.string.movie_title_river,
            R.string.movie_description_river,
            R.drawable.poster_river,
            R.string.river_poster_description
        ),
        Movie(
            UUID.randomUUID(),
            R.string.movie_title_dune3,
            R.string.movie_description_dune3,
            R.drawable.poster_dune3,
            R.string.dune3_poster_description
        ),
        Movie(
            UUID.randomUUID(),
            R.string.movie_title_behemoth,
            R.string.movie_description_behemoth,
            R.drawable.poster_behemoth,
            R.string.behemoth_poster_description
        ),
        Movie(
            UUID.randomUUID(),
            R.string.movie_title_jumanji,
            R.string.movie_description_jumanji,
            R.drawable.poster_jumanji,
            R.string.jumanji_poster_description
        ),
        Movie(
            UUID.randomUUID(),
            R.string.movie_title_odyssey,
            R.string.movie_description_odyssey,
            R.drawable.poster_odyssey,
            R.string.odyssey_poster_description
        ),
        Movie(
            UUID.randomUUID(),
            R.string.movie_title_agent_007_dr_no,
            R.string.movie_description_agent_007_dr_no,
            R.drawable.poster_dr_no_mpw,
            R.string.agent_007_dr_no_poster_description
        ),
        Movie(
            UUID.randomUUID(),
            R.string.movie_title_agent_007_goldeneye,
            R.string.movie_description_agent_007_goldeneye,
            R.drawable.poster_goldeneye_mpw,
            R.string.agent_007_goldeneye_poster_description
        ),
        Movie(
            UUID.randomUUID(),
            R.string.movie_title_agent_007_notimetodie,
            R.string.movie_description_agent_007_notimetodie,
            R.drawable.poster_notimetodie,
            R.string.agent_007_notimetodie_poster_description
        ),
        Movie(
            UUID.randomUUID(),
            R.string.movie_title_agent_007_octopussy,
            R.string.movie_description_agent_007_octopussy,
            R.drawable.poster_octopussy_mpw,
            R.string.agent_007_octopussy_poster_description
        ),
        Movie(
            UUID.randomUUID(),
            R.string.movie_title_project_hail_merry,
            R.string.movie_description_project_hail_merry,
            R.drawable.poster_project_hail_merry,
            R.string.project_hail_merry_poster_description
        )
    ).shuffled()
