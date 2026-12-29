package com.example.marsphotos

import com.example.marsphotos.data.MarsPhotosRepository
import com.example.marsphotos.model.MarsPhoto
import java.io.IOException

/** Репозиторий для тестов: отдаёт заданные фото и умеет падать. */
class FakeMarsPhotosRepository(
    private val photos: List<MarsPhoto> = emptyList(),
    private var failTimes: Int = 0
) : MarsPhotosRepository {

    override suspend fun getMarsPhotos(): List<MarsPhoto> {
        if (failTimes > 0) {
            failTimes -= 1
            throw IOException("Нет сети")
        }
        return photos
    }
}
