package com.practicum.playlist_maker_android_popkovnikita.data

import com.practicum.playlist_maker_android_popkovnikita.data.dto.BaseResponse

interface NetworkClient {
    fun doRequest(dto: Any): BaseResponse
}