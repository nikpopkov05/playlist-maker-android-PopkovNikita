package com.practicum.playlist_maker_android_popkovnikita.domain.api

import com.practicum.playlist_maker_android_popkovnikita.domain.model.Track

interface TracksRepository {
    fun searchTracks(expression: String): List<Track>
}