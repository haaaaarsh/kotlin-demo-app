package com.harshvardhan.kotlindemoapp.data.remote

import retrofit2.http.GET

data class ItemDto(
    val id: Int,
    val title: String,
    val body: String
)

interface ApiService {
    @GET("posts")
    suspend fun getItems(): List<ItemDto>
}