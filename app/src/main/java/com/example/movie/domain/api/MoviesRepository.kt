package com.example.movie.domain.api

import com.example.movie.domain.modeles.Movie
import com.example.movie.domain.modeles.MovieCast
import com.example.movie.domain.modeles.MovieDetails
import com.example.movie.utilit.Resource
import kotlinx.coroutines.flow.Flow

interface MoviesRepository {
    fun searchMovies(expression: String): Flow<Resource<List<Movie>>>

    fun addMovieToFavorites(movie: Movie)
    fun removeMovieFromFavorites(movie: Movie)

    // для Fragment Detali

    fun getMovieDetails(movieId: String): Flow<Resource<MovieDetails>>

    fun getMovieCast(movieId: String): Flow<Resource<MovieCast>>


}