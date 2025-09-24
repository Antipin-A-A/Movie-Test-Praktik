package com.example.movie.data.dto

import com.example.movie.data.db.PersonDto

class NamesSearchResponse(val searchType: String,
val expression: String,
val results: List<PersonDto>) : Response()