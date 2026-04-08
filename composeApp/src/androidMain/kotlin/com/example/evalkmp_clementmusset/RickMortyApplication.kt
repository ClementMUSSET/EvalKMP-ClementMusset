package com.example.evalkmp_clementmusset

import android.app.Application
import com.example.evalkmp_clementmusset.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class RickMortyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@RickMortyApplication)
            modules(appModule)
        }
    }
}
