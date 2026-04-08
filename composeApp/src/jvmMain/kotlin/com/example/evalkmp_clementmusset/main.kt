package com.example.evalkmp_clementmusset

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.example.evalkmp_clementmusset.di.appModule
import com.example.evalkmp_clementmusset.presentation.MasterDetailScreen
import com.example.evalkmp_clementmusset.presentation.designsystem.AppTheme
import org.koin.core.context.startKoin

fun main() {
    startKoin {
        modules(appModule)
    }
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "Rick & Morty Locations",
        ) {
            AppTheme {
                MasterDetailScreen()
            }
        }
    }
}
