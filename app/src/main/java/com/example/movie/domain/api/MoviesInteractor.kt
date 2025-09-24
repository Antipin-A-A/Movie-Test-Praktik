package com.example.movie.domain.api

import com.example.movie.domain.modeles.Movie
import com.example.movie.domain.modeles.MovieCast
import com.example.movie.domain.modeles.MovieDetails
import com.example.movie.domain.modeles.Person
import kotlinx.coroutines.flow.Flow

interface MoviesInteractor {

    fun searchMovies(expression: String): Flow<Pair<List<Movie>?, String?>>

    fun addMovieToFavorites(movie: Movie)
    fun removeMovieFromFavorites(movie: Movie)

    // для Fragment Detali
    fun getMoviesDetails(movieId: String): Flow<Pair<MovieDetails?, String?>>

    // для Cast Fragment
    fun getMovieCast(movieId: String): Flow<Pair<MovieCast?, String?>>

}
/*Для передачи результатов поискового запроса, который будет выполняться в отдельном потоке,
нужен Callback. Его роль здесь выполняет MoviesConsumer, описанный в качестве вложенного интерфейса.*/