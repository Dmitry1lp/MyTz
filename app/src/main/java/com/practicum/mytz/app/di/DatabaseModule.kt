package com.practicum.mytz.app.di

import androidx.room.Room
import com.practicum.mytz.core.database.DatabaseBenchmark
import com.practicum.mytz.core.database.TestDataGenerator
import com.practicum.mytz.core.database.db.TzDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val databaseModule = module {

    single<TzDatabase> {

        Room.databaseBuilder(
            androidContext(),
            TzDatabase::class.java,
            "requests_database_v2"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    single {
        get<TzDatabase>().employeeDao()
    }

    single {
        get<TzDatabase>().requestDao()
    }

    single {
        TestDataGenerator(get(),get())
    }

    single {
        DatabaseBenchmark(get(), get())
    }
}