package com.example.movie.data.network

import android.util.Log
import com.example.movie.data.NetworkClient
import com.example.movie.data.dto.MovieCastRequest
import com.example.movie.data.dto.MovieDetailsRequest
import com.example.movie.data.dto.MoviesSearchRequest
import com.example.movie.data.dto.NamesSearchRequest
import com.example.movie.data.dto.Response
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


class RetrofitNetworkClient(
    private val retrofitManager: RetrofitManager,
    private val connectManager: ConnectManager
) : NetworkClient {

    override suspend fun doRequest(dto: Any): Response {
        if (!connectManager.isConnected()) {
            Log.i("Log1-RetrofitNetworkClient -1", "${connectManager.isConnected()}")
            return Response().apply { resultCode = -1 }
        }
        if ((dto !is MoviesSearchRequest) && (dto !is MovieDetailsRequest) && (dto !is MovieCastRequest) && (dto !is NamesSearchRequest)) {
            Log.i(
                "Log2-RetrofitNetworkClient -2",
                "${(dto !is MoviesSearchRequest) && (dto !is MovieDetailsRequest) && (dto !is MovieCastRequest)}"
            )
            return Response().apply { resultCode = 400 }
        }

        return withContext(Dispatchers.IO) {
            try {
                val response = when (dto) {
                    is NamesSearchRequest -> retrofitManager.imdbService.searchNames(dto.expression)
                    is MoviesSearchRequest -> retrofitManager.imdbService.searchMovies(dto.expression)
                    is MovieDetailsRequest -> retrofitManager.imdbService.getMovieDetails(dto.movieId)
                    /*проверить кол заменив dto as MovieDetailsRequest на dto.movieId*/
                    else -> retrofitManager.imdbService.getFullCast((dto as MovieCastRequest).movieId)
                }
                Log.i("Log3-RetrofitNetworkClient -3", "$response")
                response.apply { resultCode = 200 }
            } catch (e: Throwable) {
                Log.i("Log4-RetrofitNetworkClient -3", "${e}")
                Response().apply { resultCode = 500 }
            }
        }
    }
}