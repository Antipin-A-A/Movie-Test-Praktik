package com.example.movie.data

import com.example.movie.data.converters.MovieDbConvertor
import com.example.movie.data.db.AppDatabase
import com.example.movie.data.db.MovieEntity
import com.example.movie.domain.db.HistoryRepository
import com.example.movie.domain.modeles.Movie
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class HistoryRepositoryImpl(
    private val appDatabase: AppDatabase,
    private val movieDbConvertor: MovieDbConvertor,
) : HistoryRepository {

    override fun historyMovies(): Flow<List<Movie>> = flow {
        val movies = appDatabase.movieDao().getMovies()
        emit(convertFromMovieEntity(movies))
    }

    private fun convertFromMovieEntity(movies: List<MovieEntity>): List<Movie> {
        return movies.map { movie -> movieDbConvertor.map(movie) }
    }
}

/*Класс HistoryRepositoryImpl наследует интерфейс HistoryRepository и реализует метод
historyMovies(). Внутри этого метода создаётся поток, который запрашивает данные о фильмах
из базы данных с помощью метода getMovies() интерфейса MovieDao. Затем данные преобразуются в
объекты Movie с помощью конвертера MovieDbConvertor и возвращаются в виде потока.*/