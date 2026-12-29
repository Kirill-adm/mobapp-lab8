package com.example.marsphotos.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** Одна фотография, полученная с сервера. */
@Serializable
data class MarsPhoto(
    val id: String,
    @SerialName("img_src") val imgSrcUrl: String
)
