package com.example.movie.data

import android.content.Context
import android.util.Log
import com.example.movie.R
import com.example.movie.data.converters.MovieCastConverter
import com.example.movie.data.converters.MovieDbConvertor
import com.example.movie.data.db.AppDatabase
import com.example.movie.data.dto.MovieCastRequest
import com.example.movie.data.dto.MovieCastResponse
import com.example.movie.data.dto.MovieDetailsRequest
import com.example.movie.data.dto.MovieDetailsResponse
import com.example.movie.data.dto.MovieDto
import com.example.movie.data.dto.MoviesSearchRequest
import com.example.movie.data.dto.MoviesSearchResponse
import com.example.movie.data.dto.NamesSearchRequest
import com.example.movie.data.dto.NamesSearchResponse
import com.example.movie.domain.api.MoviesRepository
import com.example.movie.domain.modeles.Movie
import com.example.movie.domain.modeles.MovieCast
import com.example.movie.domain.modeles.MovieDetails
import com.example.movie.domain.modeles.Person
import com.example.movie.ui.model.LocalStorage
import com.example.movie.utilit.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow


class MoviesRepositoryImpl(
    private val networkClient: NetworkClient,
    // 1
    private val localStorage: LocalStorage,
    private val movieCastConverter: MovieCastConverter,
    private val context: Context,

    private val appDatabase: AppDatabase,
    private val movieDbConvertor: MovieDbConvertor

) : MoviesRepository {

    override fun searchMovies(expression: String): Flow<Resource<List<Movie>>> = flow {
        val response = networkClient.doRequest(MoviesSearchRequest(expression))
        when (response.resultCode) {
            -1 -> {
                Log.d("TRANSLATION_LOG2.1", "Status code: ${response.resultCode}")
                emit(Resource.ErrorWifi(context.getString(R.string.something_went_wrong)))
            }

            200 -> {
                Log.d("TRANSLATION_LOG2.2", "Status code: ${response.resultCode}")
                //2

                with(response as MoviesSearchResponse) {
                    val stored = localStorage.getSavedFavorites()
                    val data = results.map {
                        Movie(
                            it.id,
                            it.resultType,
                            it.image,
                            it.title,
                            it.description,
                            inFavorite = stored.contains(it.id)
                        )
                    }
                    saveMovie(results)
                    emit(Resource.Success(data))
                }
            }

            else -> {
                Log.d("TRANSLATION_LOG2.3", "Status code: ${response.resultCode}")
                emit(Resource.Error(context.getString(R.string.nothing_found)))
            }
        }
    }


    override fun addMovieToFavorites(movie: Movie) {
        localStorage.addToFavorites(movie.id)
    }

    override fun removeMovieFromFavorites(movie: Movie) {
        localStorage.removeFromFavorites(movie.id)
    }

    // для Fragment Detali
    override fun getMovieDetails(movieId: String): Flow<Resource<MovieDetails>> = flow {
        val response = networkClient.doRequest(MovieDetailsRequest(movieId))
        when (response.resultCode) {
            -1 -> {
                emit(Resource.Error("Проверьте подключение к интернету"))
            }

            200 -> {
                with(response as MovieDetailsResponse) {
                    emit(
                        Resource.Success(
                            MovieDetails(
                                id = id,
                                title = title,
                                imDbRating = imDbRating,
                                year = year,
                                countries = countries,
                                genres = genres,
                                directors = directors,
                                writers = writers,
                                stars = stars,
                                plot = plot,
                            )
                        )
                    )
                }
            }

            else -> {
                emit(Resource.Error("Ошибка сервера"))

            }
        }
    }

    override fun getMovieCast(movieId: String): Flow<Resource<MovieCast>> = flow {
        val response = networkClient.doRequest(MovieCastRequest(movieId))
        when (response.resultCode) {
            -1 -> {
                emit(Resource.Error("Проверьте подключение к интернету"))
            }

            200 -> {
                emit(
                    Resource.Success(
                        data = movieCastConverter.convert(response as MovieCastResponse)
                    )
                )
            }

            else -> {
                emit(Resource.Error("Ошибка сервера"))
            }
        }
    }


    private suspend fun saveMovie(movies: List<MovieDto>) {
        val movieEntities = movies.map { movie -> movieDbConvertor.map(movie) }
        appDatabase.movieDao().insertMovies(movieEntities)
    }
}
