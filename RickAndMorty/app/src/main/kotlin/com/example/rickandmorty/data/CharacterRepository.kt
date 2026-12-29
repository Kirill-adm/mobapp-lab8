package com.example.rickandmorty.data

import com.example.rickandmorty.data.network.Character
import com.example.rickandmorty.data.network.CharacterPage
import com.example.rickandmorty.data.network.Episode
import com.example.rickandmorty.data.network.RickAndMortyApi
import com.example.rickandmorty.data.network.RickAndMortyService

interface CharacterRepository {
    suspend fun getCharacters(page: Int): CharacterPage
    suspend fun getCharacter(id: Int): Character
    suspend fun getEpisodes(character: Character): List<Episode>
}

class NetworkCharacterRepository(
    private val service: RickAndMortyService = RickAndMortyApi.service
) : CharacterRepository {

    override suspend fun getCharacters(page: Int): CharacterPage = service.getCharacters(page)

    override suspend fun getCharacter(id: Int): Character = service.getCharacter(id)

    override suspend fun getEpisodes(character: Character): List<Episode> {
        val ids = character.episode
            .mapNotNull { url -> url.substringAfterLast('/').toIntOrNull() }
            .distinct()
        if (ids.isEmpty()) return emptyList()

        // Для одной серии сервер возвращает объект, для нескольких — массив,
        // поэтому одиночный запрос обрабатывается отдельно.
        return if (ids.size == 1) {
            listOf(service.getEpisode(ids.first()))
        } else {
            service.getEpisodes(ids.joinToString(","))
        }
    }
}
