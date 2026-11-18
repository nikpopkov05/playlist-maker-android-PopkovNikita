package com.practicum.playlist_maker_android_popkovnikita.domain.api

import com.practicum.playlist_maker_android_popkovnikita.domain.model.Track

interface TrackSearchInteractor {
    fun searchTracks(expression: String): List<Track>
}