package com.example.marsphotos.data

import com.example.marsphotos.model.MarsPhoto
import com.example.marsphotos.network.MarsApi
import com.example.marsphotos.network.MarsApiService

interface MarsPhotosRepository {
    suspend fun getMarsPhotos(): List<MarsPhoto>
}

/**
 * Репозиторий поверх сети.
 *
 * Сервис передаётся параметром с значением по умолчанию: приложение
 * пользуется настоящим Retrofit, а тест подставляет фейковый сервис.
 */
class NetworkMarsPhotosRepository(
    private val service: MarsApiService = MarsApi.retrofitService
) : MarsPhotosRepository {

    override suspend fun getMarsPhotos(): List<MarsPhoto> = service.getPhotos()
}
