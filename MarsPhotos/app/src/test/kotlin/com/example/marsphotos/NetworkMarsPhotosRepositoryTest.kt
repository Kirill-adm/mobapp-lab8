package com.example.marsphotos

import com.example.marsphotos.data.NetworkMarsPhotosRepository
import com.example.marsphotos.model.MarsPhoto
import com.example.marsphotos.network.MarsApiService
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class NetworkMarsPhotosRepositoryTest {

    private class FakeMarsApiService(
        private val photos: List<MarsPhoto>
    ) : MarsApiService {
        override suspend fun getPhotos(): List<MarsPhoto> = photos
    }

    @Test
    fun repository_returnsPhotosFromService() = runTest {
        val photos = listOf(MarsPhoto("7", "https://example.com/7.jpg"))
        val repository = NetworkMarsPhotosRepository(FakeMarsApiService(photos))

        assertEquals(photos, repository.getMarsPhotos())
    }
}
