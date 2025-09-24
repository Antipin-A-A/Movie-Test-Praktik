package com.example.movie.domain.impl

import com.example.movie.domain.api.NamesInteractor
import com.example.movie.domain.api.NamesRepository
import com.example.movie.domain.modeles.Person
import com.example.movie.utilit.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NamesInteracrorImpl(private val repository: NamesRepository) : NamesInteractor {

    override fun searchNames(expression: String): Flow<Pair<List<Person>?, String?>> {
        return repository.searchNames(expression).map {
            when(it) {
                is Resource.Success -> { Pair(it.data, null)}
                is Resource.Error -> { Pair(null, it.message) }
                is Resource.ErrorWifi -> { Pair(null, it.message) }
            }
        }
    }
}