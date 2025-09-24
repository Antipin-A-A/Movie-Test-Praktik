package com.example.movie.data.converters

import com.example.movie.data.db.MovieEntity
import com.example.movie.data.dto.MovieDto
import com.example.movie.domain.modeles.Movie


class MovieDbConvertor {

    fun map(movie: MovieDto): MovieEntity {
        return MovieEntity(movie.id, movie.resultType, movie.image, movie.title, movie.description)
    }

    fun map(movie: MovieEntity): Movie {
        return Movie(movie.id, movie.resultType, movie.image, movie.title, movie.description)
    }
}
