package com.example.movie.domain.db

import com.example.movie.domain.modeles.Movie
import kotlinx.coroutines.flow.Flow

interface HistoryInteractor {
    fun historyMovies(): Flow<List<Movie>>
}