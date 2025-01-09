package com.example.movie.ui.model

import com.example.movie.core.ui.RVItem
import com.example.movie.domain.modeles.MovieCast
import com.example.movie.presentation.cast.MoviesCastRVItem

sealed interface MoviesCastState {

    data object Loading : MoviesCastState

    data class Content(
        val fullTitle: String,
        val items: List<RVItem>,
    ) : MoviesCastState

    data class Error(val errorMessage: String) : MoviesCastState
}
