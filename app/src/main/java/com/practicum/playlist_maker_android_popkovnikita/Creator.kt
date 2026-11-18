package com.practicum.playlist_maker_android_popkovnikita

import com.practicum.playlist_maker_android_popkovnikita.data.TracksRepositoryImpl
import com.practicum.playlist_maker_android_popkovnikita.domain.api.TracksRepository

object Creator {
    fun getRepository(): TracksRepository {
        return TracksRepositoryImpl(NetworkClientImpl())
    }

    fun provideTracksInteractor(): TracksInteractor {
        return TracksInteractorImpl(getRepository())
    }
}