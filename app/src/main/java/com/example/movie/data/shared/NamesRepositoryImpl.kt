package com.example.movie.data.shared

import com.example.movie.data.NetworkClient
import com.example.movie.data.dto.NamesSearchRequest
import com.example.movie.data.dto.NamesSearchResponse
import com.example.movie.domain.api.NamesRepository
import com.example.movie.domain.modeles.Person
import com.example.movie.utilit.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class NamesRepositoryImpl(private val networkClient: NetworkClient) : NamesRepository {
    override fun searchNames(expression: String): Flow<Resource<List<Person>>> = flow {
        val response = networkClient.doRequest(NamesSearchRequest(expression))
        when (response.resultCode) {
            -1 -> {
                emit(Resource.Error("Проверьте подключение к интернету"))
            }
            200 -> {
                with(response as NamesSearchResponse) {
                    val data = results.map {
                        Person(
                            it.id,
                            it.title,
                            it.description,
                            it.image,
                        )
                    }
                    emit(Resource.Success(data))
                }
            }

            else -> {
                emit(Resource.Error("Ошибка сервера"))
            }
        }
    }
}