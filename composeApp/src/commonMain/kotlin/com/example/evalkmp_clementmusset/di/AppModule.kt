package com.example.evalkmp_clementmusset.di

import com.example.evalkmp_clementmusset.audio.SoundManager
import com.example.evalkmp_clementmusset.data.local.dao.InMemoryLocationDao
import com.example.evalkmp_clementmusset.data.local.dao.LocationDao
import com.example.evalkmp_clementmusset.data.remote.service.LocationService
import com.example.evalkmp_clementmusset.data.remote.service.LocationServiceImpl
import com.example.evalkmp_clementmusset.data.repository.LocationRepositoryImpl
import com.example.evalkmp_clementmusset.domain.repository.LocationRepository
import com.example.evalkmp_clementmusset.presentation.locationdetail.LocationDetailViewModel
import com.example.evalkmp_clementmusset.presentation.locationlist.LocationListViewModel
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    // ── Réseau ──────────────────────────────────────────────────────────────
    single {
        HttpClient {
            install(ContentNegotiation) {
                json(Json { ignoreUnknownKeys = true })
            }
        }
    }
    single<LocationService> { LocationServiceImpl(get()) }

    // ── Cache local (stub en mémoire — remplacer par Room/SQLDelight) ───────
    single<LocationDao> { InMemoryLocationDao() }

    // ── Repository ──────────────────────────────────────────────────────────
    single<LocationRepository> { LocationRepositoryImpl(get(), get()) }

    // ── Audio ────────────────────────────────────────────────────────────────
    single<SoundManager> { SoundManager() }

    // ── ViewModels ──────────────────────────────────────────────────────────
    viewModel { LocationListViewModel(get(), get()) }
    viewModel { LocationDetailViewModel(get()) }
}
