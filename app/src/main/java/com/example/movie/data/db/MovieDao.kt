package com.example.movie.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface MovieDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMovies(movies: List<MovieEntity>)

    @Query("SELECT * FROM movie_table")
    suspend fun getMovies(): List<MovieEntity>

}

/*Этот код представляет интерфейс MovieDao, который определяет два метода для работы
с таблицей movie_table базы данных в приложении:
Метод insertMovies принимает список объектов MovieEntity в качестве параметра и
выполняет операцию вставки данных в таблицу movie_table. Параметр onConflict определяет
стратегию разрешения конфликтов при вставке данных (в данном случае REPLACE). При помощи
этого метода мы будем добавлять в базу данных фильмы, которые пользователь запросил на
экране поиска.
Метод getMovies возвращает список объектов MovieEntity из таблицы movie_table по запросу
SELECT * FROM movie_table. Данный метод понадобится нам непосредственно на экране истории
запроса. Он будет вычитывать все доступные фильмы, которые пользователь подгружал ранее.
А suspend обозначает асинхронный характер метода, то есть он может выполняться в фоновом
потоке. Функции, объявленные как suspend, могут быть выполнены в фоновом потоке и возвращать
результат выполнения. Это позволяет избежать блокировки основного потока выполнения приложения
при ожидании ответа от базы данных.*/