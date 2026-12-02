package com.practicum.playlist_maker_android_popkovnikita.data.di

import com.practicum.playlist_maker_android_popkovnikita.data.NetworkClient
import com.practicum.playlist_maker_android_popkovnikita.data.network.RetrofitNetworkClient
import com.practicum.playlist_maker_android_popkovnikita.domain.api.TracksRepository
import com.practicum.playlist_maker_android_popkovnikita.domain.impl.TracksRepositoryImpl
import org.koin.dsl.module

val repositoryModule = module {
    factory<NetworkClient> {
        RetrofitNetworkClient()
    }
    factory<TracksRepository> {
        TracksRepositoryImpl(get())
    }
}