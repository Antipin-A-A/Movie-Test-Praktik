package com.example.movie.domain.impl

import com.example.movie.domain.modeles.Movie
import com.example.movie.utilit.Resource
import com.example.movie.domain.api.MoviesInteractor
import com.example.movie.domain.api.MoviesRepository
import com.example.movie.domain.modeles.MovieCast
import com.example.movie.domain.modeles.MovieDetails
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.concurrent.Executors

class MoviesInteractorImpl(private val repository: MoviesRepository) : MoviesInteractor {

    private val executor = Executors.newCachedThreadPool()

    override fun searchMovies(expression: String): Flow<Pair<List<Movie>?, String?>> {
        return repository.searchMovies(expression).map{ result ->
            when(result) {
                is Resource.Success -> { Pair(result.data, null)}
                is Resource.Error -> { Pair(null, result.message) }
                is Resource.ErrorWifi -> { Pair(null, result.message) }
            }
        }
    }
    // для Fragment Detali
    override fun getMoviesDetails(movieId: String): Flow<Pair<MovieDetails?, String?>> {
        return repository.getMovieDetails(movieId).map { result ->
            when (result) {
                is Resource.Success -> {
                    Pair(result.data, null)
                }

                is Resource.Error -> {
                    Pair(result.data, result.message)
                }

                is Resource.ErrorWifi -> {
                    Pair(result.data, result.message)
                }
            }
        }
    }

    override fun getMovieCast(movieId: String): Flow<Pair<MovieCast?, String?>> {
        return repository.getMovieCast(movieId).map { resource ->
            when (resource ) {
                is Resource.Success -> {
                    Pair(resource.data, null)
                }
                is Resource.Error -> {
                    Pair(resource.data, resource.message)
                }
                is Resource.ErrorWifi -> {
                  Pair(resource.data, resource.message)
                }
            }
        }
    }

    override fun addMovieToFavorites(movie: Movie) {
        repository.addMovieToFavorites(movie)
    }

    override fun removeMovieFromFavorites(movie: Movie) {
        repository.removeMovieFromFavorites(movie)
    }
}



/*Метод репозитория searchMovies() вызывает одноимённый метод сетевого клиента,
в котором выполняется синхронный сетевой запрос. Поскольку Interactor — последний рубеж перед
слоем представления, здесь нужно создать поток ради выполнения запроса.
Для запуска новых потоков мы снова используем executor.
Здесь можно было бы пересортировать список фильмов, отфильтровать, убрав ненужные результаты поиска,
но в нашем примере этого не требуется. Поэтому сразу передаём полученный результат в метод consume().*/