package com.example.ktor_get_request.model

// fields in my RecyclerView
sealed class RecyclerCharactersData {
    data class Item(
        val name: String,
        val status: String,
        val species: String,
    ) : RecyclerCharactersData()

    data class Title(val text: String) : RecyclerCharactersData() // for title
}