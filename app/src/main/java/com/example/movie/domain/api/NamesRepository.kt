package com.example.movie.domain.api

import com.example.movie.domain.modeles.Person
import com.example.movie.utilit.Resource
import kotlinx.coroutines.flow.Flow

interface NamesRepository {
    fun searchNames(expression: String): Flow<Resource<List<Person>>>
}