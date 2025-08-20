package com.example.disney_api.disneyapi

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object API_cliente {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.disneyapi.dev/") // Verifique se essa é sua URL correta
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val instance: Disney_api = retrofit.create(Disney_api::class.java)
}
