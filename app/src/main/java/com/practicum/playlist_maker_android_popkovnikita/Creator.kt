package com.practicum.playlist_maker_android_popkovnikita

import com.practicum.playlist_maker_android_popkovnikita.data.TracksRepositoryImpl
import com.practicum.playlist_maker_android_popkovnikita.data.network.RetrofitNetworkClient
import com.practicum.playlist_maker_android_popkovnikita.domain.api.TrackSearchInteractor
import com.practicum.playlist_maker_android_popkovnikita.domain.api.TracksRepository
import com.practicum.playlist_maker_android_popkovnikita.domain.impl.TrackSearchInteractorImpl

object Creator {
    private fun getTracksRepository(): TracksRepository {
        return TracksRepositoryImpl(RetrofitNetworkClient())
    }

    fun provideTrackSearchInteractor(): TrackSearchInteractor {
        return TrackSearchInteractorImpl(getTracksRepository())
    }
}