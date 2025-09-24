package com.example.movie.di

import android.content.Context
import androidx.room.Room
import com.example.movie.data.HistoryRepositoryImpl
import com.example.movie.data.NetworkClient
import com.example.movie.data.converters.MovieCastConverter
import com.example.movie.data.network.ConnectManager
import com.example.movie.data.MoviesRepositoryImpl
import com.example.movie.data.converters.MovieDbConvertor
import com.example.movie.data.db.AppDatabase
import com.example.movie.data.network.RetrofitManager
import com.example.movie.data.network.RetrofitNetworkClient
import com.example.movie.data.shared.NamesRepositoryImpl
import com.example.movie.domain.api.MoviesInteractor
import com.example.movie.domain.api.MoviesRepository
import com.example.movie.domain.api.NamesInteractor
import com.example.movie.domain.api.NamesRepository
import com.example.movie.domain.db.HistoryInteractor
import com.example.movie.domain.db.HistoryRepository
import com.example.movie.domain.impl.HistoryInteractorImpl
import com.example.movie.domain.impl.MoviesInteractorImpl
import com.example.movie.domain.impl.NamesInteracrorImpl
import com.example.movie.presentation.history.HistoryViewModel
import com.example.movie.ui.model.LocalStorage
import com.example.movie.presentation.viewModel.AboutViewModel
import com.example.movie.presentation.cast.MoviesCastViewModel
import com.example.movie.presentation.movies.MoviesSearchViewModel
import com.example.movie.presentation.viewModel.PosterViewModel

import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val movieModule = module {

    single {
        androidContext().getSharedPreferences("task_preferences", Context.MODE_PRIVATE)
    }

    single<NetworkClient> {
        RetrofitNetworkClient(get(), get())
    }


    single<MoviesRepository> {
        MoviesRepositoryImpl(get(), get(), get(), androidContext(),get(),get())
    }
    single { RetrofitManager() }
    single { ConnectManager(androidContext()) }
    single { LocalStorage(get()) }


    single<MoviesInteractor> {
        MoviesInteractorImpl(get())
    }

    single { Room.databaseBuilder(androidContext(), AppDatabase::class.java, "database.db").build() }

    single<HistoryRepository> {
        HistoryRepositoryImpl(get(), get())
    }

    single<HistoryInteractor> {
        HistoryInteractorImpl(get())
    }

    single<NamesRepository> {
        NamesRepositoryImpl(get())
    }

    single<NamesInteractor> {
        NamesInteracrorImpl(get())
    }

// Добавили фабрику для конвертера
    factory { MovieCastConverter() }

    factory { MovieDbConvertor() }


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

    viewModel {
        HistoryViewModel(androidContext(),get())
    }
}

