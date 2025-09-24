package com.example.movie.presentation.history

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movie.R
import com.example.movie.domain.db.HistoryInteractor
import com.example.movie.domain.modeles.Movie
import kotlinx.coroutines.launch

class HistoryViewModel(
    private val context: Context,
    private val historyInteractor: HistoryInteractor
) : ViewModel() {

    private val stateLiveData = MutableLiveData<HistoryState>()

    fun observeState(): LiveData<HistoryState> = stateLiveData

    fun fillData() {
        renderState(HistoryState.Loading)
        viewModelScope.launch {
            historyInteractor
                .historyMovies()
                .collect { movies ->
                    processResult(movies)
                }
        }
    }

    private fun processResult(movies: List<Movie>) {
        if (movies.isEmpty()) {
            renderState(HistoryState.Empty(context.getString(R.string.nothing_found)))
        } else {
            renderState(HistoryState.Content(movies))
        }
    }

    private fun renderState(state: HistoryState) {
        stateLiveData.postValue(state)
    }
}

/*Класс HistoryViewModel наследуется от класса ViewModel и имеет поле состояния State-класса,
который представляет собой MutableLiveData, содержащий текущее состояние экрана.
В методе observeState() мы получаем доступ к актуальному состоянию State-класса и возвращаем его
в качестве LiveData.
Метод fillData() используется для загрузки данных из базы данных и обновления состояния
приложения. Здесь мы сначала устанавливаем начальное состояние приложения Loading,
затем запускаем корутину в background-потоке с помощью viewModelScope, которая загружает данные
из базы данных через HistoryInteractor.*/