package com.practicum.playlist_maker_android_popkovnikita.data.network

import com.practicum.playlist_maker_android_popkovnikita.data.NetworkClient
import com.practicum.playlist_maker_android_popkovnikita.data.dto.BaseResponse
import com.practicum.playlist_maker_android_popkovnikita.data.dto.TrackSearchResponse

class RetrofitNetworkClient : NetworkClient {
    override fun doRequest(dto: Any): BaseResponse {
        return TrackSearchResponse(listOf())
    }
}