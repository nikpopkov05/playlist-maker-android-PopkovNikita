package com.practicum.playlist_maker_android_popkovnikita

import android.app.Application
import com.practicum.playlist_maker_android_popkovnikita.data.di.repositoryModule
import com.practicum.playlist_maker_android_popkovnikita.ui.view_model.SearchViewModel
import com.practicum.playlist_maker_android_popkovnikita.ui.view_model.TrackViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.context.startKoin
import org.koin.dsl.module

class MyApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MyApplication)
            val viewModelModule = module {
                viewModel {
                    SearchViewModel(get())
                }
                viewModel {
                    TrackViewModel(get())
                }
            }
            modules(repositoryModule, viewModelModule)
        }
    }
}