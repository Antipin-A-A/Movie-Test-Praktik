package com.example.movie

import android.app.Application
import androidx.core.content.ContentProviderCompat.requireContext
import com.example.movie.di.moviesActivity
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class App : Application() {
    
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(moviesActivity)
        }
    }

}