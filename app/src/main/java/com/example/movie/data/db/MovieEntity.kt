package com.example.movie.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "movie_table")
data class MovieEntity(
    @PrimaryKey
    val id: String,
    val resultType: String,
    val image: String,
    val title: String,
    val description: String,
)
/*Класс MovieEntity используется для представления информации о фильмах в базе
данных приложения. @Entity(tableName = "movie_table") обозначает, что класс MovieEntity
 является сущностью таблицы movie_table. А val id: String обозначает, что поле id имеет
 строковый тип и является первичным ключом таблицы (аннотация PrimaryKey). Остальные поля
 также имеют строковый тип: resultType, image, title, description.*/