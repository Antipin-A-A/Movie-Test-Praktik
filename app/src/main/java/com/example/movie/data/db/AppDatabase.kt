package com.example.movie.data.db

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(version = 1, entities = [MovieEntity::class])
abstract class AppDatabase: RoomDatabase() {
    abstract fun movieDao(): MovieDao
}

/*Этот код представляет класс AppDatabase, который наследуется от интерфейса RoomDatabase.
Класс определяет функцию movieDao(), которая возвращает объект MovieDao — интерфейс для работы
с сущностями таблицы movie_table в приложении. Параметр version указывает версию базы данных,
которая должна быть использована при создании экземпляра класса AppDatabase. Параметр entities
определяет список классов сущностей, которые должны быть зарегистрированы в базе данных.*/