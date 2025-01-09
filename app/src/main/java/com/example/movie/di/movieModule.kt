package com.example.movie.di

import android.content.Context
import com.example.movie.data.NetworkClient
import com.example.movie.data.converters.MovieCastConverter
import com.example.movie.data.network.ConnectManager
import com.example.movie.data.MoviesRepositoryImpl
import com.example.movie.data.network.RetrofitManager
import com.example.movie.data.network.RetrofitNetworkClient
import com.example.movie.domain.api.MoviesInteractor
import com.example.movie.domain.api.MoviesRepository
import com.example.movie.domain.impl.MoviesInteractorImpl
import com.example.movie.ui.model.LocalStorage
import com.example.movie.ui.viewModel.AboutViewModel
import com.example.movie.ui.viewModel.MoviesCastViewModel
import com.example.movie.ui.viewModel.MoviesSearchViewModel
import com.example.movie.ui.viewModel.PosterViewModel

import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val moviesActivity = module {

    single {
        androidContext().getSharedPreferences("task_preferences", Context.MODE_PRIVATE)
    }

    single<NetworkClient> {
        RetrofitNetworkClient(get(), get())
    }


    single<MoviesRepository> {
        MoviesRepositoryImpl(get(), get(), get(), androidContext())
    }
    single { RetrofitManager() }
    single { ConnectManager(androidContext()) }
    single { LocalStorage(get()) }


    single<MoviesInteractor> {
        MoviesInteractorImpl(get())
    }
// Добавили фабрику для конвертера
    factory { MovieCastConverter() }


    viewModel {
        MoviesSearchViewModel(get())
    }

    viewModel {(movieId: String) ->
        AboutViewModel(movieId, get())
    }

    viewModel {(posterUrl: String) ->
        PosterViewModel(posterUrl)
    }

    viewModel { (movieId: String) ->
        MoviesCastViewModel(movieId, get())
    }
}

