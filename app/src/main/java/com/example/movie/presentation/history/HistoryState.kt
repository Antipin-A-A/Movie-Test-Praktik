package com.example.movie.presentation.history

import com.example.movie.domain.modeles.Movie

sealed interface HistoryState {

    data object  Loading: HistoryState

    data class Content(
        val movies: List<Movie>
    ):HistoryState

    data class Empty(
        val message: String
    ) : HistoryState
}

/*Интерфейс определяет три состояния: Loading, Content и Empty.
Состояние Loading указывает на то, что данные ещё не загружены, а состояние
Content содержит список фильмов. Состояние Empty используется, когда данные
отсутствуют или недоступны.*/