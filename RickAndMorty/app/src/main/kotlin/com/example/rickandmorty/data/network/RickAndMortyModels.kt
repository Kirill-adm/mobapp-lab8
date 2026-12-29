package com.example.rickandmorty.data.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NamedResource(val name: String = "")

@Serializable
data class Character(
    val id: Int,
    val name: String,
    val status: String = "",
    val species: String = "",
    val type: String = "",
    val gender: String = "",
    val origin: NamedResource = NamedResource(),
    val location: NamedResource = NamedResource(),
    val image: String = "",
    val episode: List<String> = emptyList()
)

@Serializable
data class PageInfo(
    val count: Int = 0,
    val pages: Int = 0,
    val next: String? = null,
    val prev: String? = null
)

@Serializable
data class CharacterPage(
    val info: PageInfo = PageInfo(),
    val results: List<Character> = emptyList()
)

@Serializable
data class Episode(
    val id: Int,
    val name: String,
    @SerialName("air_date") val airDate: String = "",
    val episode: String = ""
)
