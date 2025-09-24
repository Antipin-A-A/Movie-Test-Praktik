package com.example.movie.domain.db

import com.example.movie.domain.modeles.Movie
import kotlinx.coroutines.flow.Flow

interface HistoryRepository {
    fun historyMovies(): Flow<List<Movie>>
}
/*Интерфейс HistoryRepository нужен для работы с данными о фильмах,
 которые были запрошены через сеть ранее. Интерфейс HistoryRepository определяет один метод
 historyMovies(), который возвращает Flow-список фильмов. А Flow — это механизм обработки
 данных в Kotlin, который позволяет создавать потоки данных, которые могут быть использованы
 для асинхронного взаимодействия с другими компонентами приложения. Flow представляет собой
 поток элементов, который можно использовать для обработки и представления данных в приложении.*/