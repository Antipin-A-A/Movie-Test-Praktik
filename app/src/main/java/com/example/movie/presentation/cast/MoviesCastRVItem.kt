package com.example.movie.presentation.cast

import com.example.movie.core.ui.RVItem
import com.example.movie.domain.modeles.MovieCastPerson
import com.example.movie.ui.model.MoviesCastState

sealed interface MoviesCastRVItem:RVItem {
    data class HeaderItem(
        val headerText: String,
    ) : MoviesCastRVItem

    data class PersonItem(
        val data: MovieCastPerson,
    ) : MoviesCastRVItem

}