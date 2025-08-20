package com.example.disney_api.disneyapi

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface Disney_api {
    @GET("character/{id}")
    fun getDisney(@Path("id") id: Int): Call<Disney_response>
}
