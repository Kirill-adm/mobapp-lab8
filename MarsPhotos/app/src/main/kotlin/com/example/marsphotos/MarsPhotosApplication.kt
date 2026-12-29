package com.example.marsphotos

import android.app.Application
import com.example.marsphotos.data.AppContainer
import com.example.marsphotos.data.DefaultAppContainer

/**
 * Точка, где создаётся контейнер зависимостей.
 *
 * ViewModel не знает, откуда берутся данные: приложение передаёт ей
 * готовый репозиторий из контейнера.
 */
class MarsPhotosApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}
