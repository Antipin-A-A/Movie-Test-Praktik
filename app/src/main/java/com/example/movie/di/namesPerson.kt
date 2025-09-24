package com.example.movie.di

import com.example.movie.data.MoviesRepositoryImpl
import com.example.movie.data.converters.MovieCastConverter
import com.example.movie.data.shared.NamesRepositoryImpl
import com.example.movie.domain.api.MoviesInteractor
import com.example.movie.domain.api.MoviesRepository
import com.example.movie.domain.api.NamesInteractor
import com.example.movie.domain.api.NamesRepository
import com.example.movie.domain.impl.MoviesInteractorImpl
import com.example.movie.domain.impl.NamesInteracrorImpl
import com.example.movie.presentation.names.NamesViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val repositoryModule = module {

viewModel {
    NamesViewModel(androidContext(),get())
}

}

