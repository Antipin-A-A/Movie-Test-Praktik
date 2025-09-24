package com.example.movie.presentation.names

import com.example.movie.domain.modeles.Person

sealed interface NamesState {

    data object Loading : NamesState

    data class Content(
        val persons: List<Person>
    ) : NamesState

    data class Error(
        val message: String
    ) : NamesState

    data class Empty(
        val message: String
    ) : NamesState

}