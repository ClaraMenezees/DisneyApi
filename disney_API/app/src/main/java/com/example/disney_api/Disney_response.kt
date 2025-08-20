package com.example.disney_api.disneyapi

data class Disney_response(
    val data: PersonagemData
)

data class PersonagemData(
    val name: String,
    val imageUrl: String
)
