package com.example.movie.domain.impl

import com.example.movie.domain.db.HistoryInteractor
import com.example.movie.domain.db.HistoryRepository
import com.example.movie.domain.modeles.Movie
import kotlinx.coroutines.flow.Flow

class HistoryInteractorImpl(
    private val historyRepository: HistoryRepository
) : HistoryInteractor {

    override fun historyMovies(): Flow<List<Movie>> {
        return historyRepository.historyMovies()
    }
}