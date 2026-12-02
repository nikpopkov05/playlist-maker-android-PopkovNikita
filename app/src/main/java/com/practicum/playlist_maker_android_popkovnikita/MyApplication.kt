package com.practicum.playlist_maker_android_popkovnikita

import android.app.Application
import com.practicum.playlist_maker_android_popkovnikita.data.di.repositoryModule
import com.practicum.playlist_maker_android_popkovnikita.ui.view_model.SearchViewModel
import com.practicum.playlist_maker_android_popkovnikita.ui.view_model.TrackViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.context.startKoin
import org.koin.dsl.module

private val viewModelModule = module {
    viewModel {
        SearchViewModel(tracksRepository = get())
    }
    viewModel {
        TrackViewModel(repository = get())
    }
}

class MyApplication : Application() {

    override fun onCreate() {
        super.onCreate()
    }
}