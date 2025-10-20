package com.example.ktor_get_request.network

import com.example.ktor_get_request.model.Character
import com.example.ktor_get_request.model.RickAndMortyResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.serialization.json.Json

suspend fun parseJson(path: String): List<Character> {
    val client = HttpClient()
    val response = client.get(path)
    val jsonString = response.body<String>()

    val json = Json {
        ignoreUnknownKeys = true
    }

    val apiResponse = json.decodeFromString<RickAndMortyResponse>(jsonString)
    val characters = apiResponse.results

    return characters
}