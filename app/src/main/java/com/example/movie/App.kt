package com.example.movie

import android.app.Application
import com.example.movie.di.movieModule
import com.example.movie.di.repositoryModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class App : Application() {
    
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(movieModule, repositoryModule)
        }
    }

}