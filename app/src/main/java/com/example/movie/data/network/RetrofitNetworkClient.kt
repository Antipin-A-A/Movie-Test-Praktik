package com.example.movie.data.network

import android.util.Log
import com.example.movie.data.NetworkClient
import com.example.movie.data.dto.MovieCastRequest
import com.example.movie.data.dto.MovieDetailsRequest
import com.example.movie.data.dto.MoviesSearchRequest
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
            if ((dto !is MoviesSearchRequest) && (dto !is MovieDetailsRequest) && (dto !is MovieCastRequest)) {
                Log.i("Log2-RetrofitNetworkClient -2", "${(dto !is MoviesSearchRequest) && (dto !is MovieDetailsRequest) && (dto !is MovieCastRequest)}")
                return Response().apply { resultCode = 400 }
            }
//                return withContext(Dispatchers.IO){
//            try {
//                val response = retrofitManager.imdbService.searchMovies(dto.expression)
//                Log.i("Log3-RetrofitNetworkClient -3", "$response")
//                response.apply { resultCode = 200 }
//            }catch (e: Throwable){
//                Log.i("Log4-RetrofitNetworkClient -3", "$e")
//                Response().apply { resultCode = 500 }
//            }
//        }
            return withContext(Dispatchers.IO) {
                try {
                    val response = when (dto) {
                        is MoviesSearchRequest -> retrofitManager.imdbService.searchMovies(dto.expression)
                        is MovieDetailsRequest -> retrofitManager.imdbService.getMovieDetails(dto.movieId)
                        /*проверить кол заменив dto as MovieDetailsRequest на dto.movieId*/
                        else ->  retrofitManager.imdbService.getFullCast((dto as MovieCastRequest).movieId)
                    }
                    Log.i("Log3-RetrofitNetworkClient -3", "$response")
                    response.apply { resultCode = 200 }
                } catch (e: Throwable) {
                    Log.i("Log4-RetrofitNetworkClient -3", "${e}")
                    Response().apply { resultCode = 500 }
                }
            }
//            val resp = when (dto) {
//
//                is MovieDetailsRequest -> { retrofitManager.imdbService.getMovieDetails(dto.movieId).execute() }
//                        /*проверить кол заменив dto as MovieDetailsRequest на dto.movieId*/
//                else -> { retrofitManager.imdbService.getFullCast((dto as MovieCastRequest).movieId).execute() }
//            }
//            val body = resp.body()
//            return if (body != null) {
//                body.apply { resultCode = resp.code() }
//            } else {
//                Response().apply { resultCode = resp.code() }
//            }

    }

//    override suspend fun doRequest(dto: Any): Response {
//        if (!connectManager.isConnected()) {
//            return Response().apply { resultCode = -1 }
//        }
//        if ((dto !is MoviesSearchRequest) /*&&(dto2 !is MovieDetailsRequest) && (dto2 !is MovieCastRequest)*/) {
//            return Response().apply { resultCode = 400 }
//        }
//
//        return withContext(Dispatchers.IO){
//            try {
//                val response = retrofitManager.imdbService.searchMovies(dto.expression)
//                response.apply { resultCode = 200 }
//            }catch (e: Throwable){
//                Response().apply { resultCode = 500 }
//            }
//        }
//    }

//    private fun isConnected() {
//        // этот метод остался без изменений (Спринт 16. Тема 1)
//        // вынесен в класс ConnectManager
//    }
}