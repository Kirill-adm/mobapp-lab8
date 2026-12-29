package com.example.rickandmorty.data.network

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

private const val BASE_URL = "https://rickandmortyapi.com/api/"

interface RickAndMortyService {
    @GET("character")
    suspend fun getCharacters(@Query("page") page: Int): CharacterPage

    @GET("character/{id}")
    suspend fun getCharacter(@Path("id") id: Int): Character

    @GET("episode/{id}")
    suspend fun getEpisode(@Path("id") id: Int): Episode

    /** Серии запрашиваются пачкой: сервер принимает идентификаторы через запятую. */
    @GET("episode/{ids}")
    suspend fun getEpisodes(@Path(value = "ids", encoded = true) ids: String): List<Episode>
}

object RickAndMortyApi {
    private val json = Json { ignoreUnknownKeys = true }

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
    }

    val service: RickAndMortyService by lazy {
        retrofit.create(RickAndMortyService::class.java)
    }
}
