package com.example.rickandmorty.data

import com.example.rickandmorty.data.network.RickAndMortyApi
import com.example.rickandmorty.data.network.RickAndMortyService

interface AppContainer {
    val characterRepository: CharacterRepository
}

class DefaultAppContainer : AppContainer {

    private val service: RickAndMortyService by lazy { RickAndMortyApi.service }

    override val characterRepository: CharacterRepository by lazy {
        NetworkCharacterRepository(service)
    }
}
