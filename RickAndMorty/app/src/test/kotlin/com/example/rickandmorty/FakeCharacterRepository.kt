package com.example.rickandmorty

import com.example.rickandmorty.data.CharacterRepository
import com.example.rickandmorty.data.network.Character
import com.example.rickandmorty.data.network.CharacterPage
import com.example.rickandmorty.data.network.Episode
import com.example.rickandmorty.data.network.NamedResource
import com.example.rickandmorty.data.network.PageInfo
import java.io.IOException

fun character(
    id: Int,
    name: String = "Персонаж $id",
    episodeUrls: List<String> = listOf("https://rickandmortyapi.com/api/episode/1")
) = Character(
    id = id,
    name = name,
    species = "Human",
    origin = NamedResource("Earth"),
    location = NamedResource("Earth"),
    episode = episodeUrls
)

fun episode(id: Int) = Episode(
    id = id,
    name = "Серия $id",
    airDate = "December 2, 2013",
    episode = "S01E0$id"
)

class FakeCharacterRepository(
    private val pages: List<CharacterPage> = emptyList(),
    private val details: Map<Int, Character> = emptyMap(),
    private val episodes: List<Episode> = emptyList(),
    var failCharacters: Boolean = false,
    var failDetails: Boolean = false
) : CharacterRepository {

    val requestedPages = mutableListOf<Int>()

    override suspend fun getCharacters(page: Int): CharacterPage {
        requestedPages += page
        if (failCharacters) throw IOException("Нет сети")
        return pages.getOrElse(page - 1) { pages.last() }
    }

    override suspend fun getCharacter(id: Int): Character {
        if (failDetails) throw IOException("Нет сети")
        return details.getValue(id)
    }

    override suspend fun getEpisodes(character: Character): List<Episode> = episodes
}
