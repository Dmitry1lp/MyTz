package com.practicum.mytz.app

import android.app.Application
import com.practicum.mytz.app.di.databaseModule
import com.practicum.mytz.app.di.interactorModule
import com.practicum.mytz.app.di.repositoryModule
import com.practicum.mytz.app.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class App : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {

            androidContext(this@App)

            modules(
                databaseModule,
                repositoryModule,
                interactorModule,
                viewModelModule
            )
        }
    }
}