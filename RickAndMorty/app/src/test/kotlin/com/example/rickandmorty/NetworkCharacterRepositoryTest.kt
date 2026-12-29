package com.example.rickandmorty

import com.example.rickandmorty.data.NetworkCharacterRepository
import com.example.rickandmorty.data.network.Character
import com.example.rickandmorty.data.network.CharacterPage
import com.example.rickandmorty.data.network.Episode
import com.example.rickandmorty.data.network.RickAndMortyService
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class NetworkCharacterRepositoryTest {

    private class FakeService(private val episodes: List<Episode>) : RickAndMortyService {
        var requestedIds: String? = null
        var requestedSingleId: Int? = null

        override suspend fun getCharacters(page: Int): CharacterPage =
            CharacterPage(results = listOf(character(1)))

        override suspend fun getCharacter(id: Int): Character = character(id)

        override suspend fun getEpisode(id: Int): Episode {
            requestedSingleId = id
            return episodes.first()
        }

        override suspend fun getEpisodes(ids: String): List<Episode> {
            requestedIds = ids
            return episodes
        }
    }

    @Test
    fun repository_getCharacters_returnsPage() = runTest {
        val repository = NetworkCharacterRepository(FakeService(emptyList()))

        assertEquals(1, repository.getCharacters(1).results.size)
    }

    @Test
    fun repository_severalEpisodes_requestsSingleBatch() = runTest {
        val service = FakeService(listOf(episode(1), episode(2)))
        val repository = NetworkCharacterRepository(service)
        val character = character(
            id = 1,
            episodeUrls = listOf(
                "https://rickandmortyapi.com/api/episode/1",
                "https://rickandmortyapi.com/api/episode/2"
            )
        )

        val result = repository.getEpisodes(character)

        assertEquals("1,2", service.requestedIds)
        assertEquals(2, result.size)
    }

    @Test
    fun repository_singleEpisode_requestsItSeparately() = runTest {
        val service = FakeService(listOf(episode(3)))
        val repository = NetworkCharacterRepository(service)
        val character = character(
            id = 1,
            episodeUrls = listOf("https://rickandmortyapi.com/api/episode/3")
        )

        repository.getEpisodes(character)

        assertEquals(3, service.requestedSingleId)
    }
}
