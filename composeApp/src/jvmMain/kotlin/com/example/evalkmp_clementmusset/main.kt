package com.example.evalkmp_clementmusset

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "EvalKMPClementMusset",
    ) {
        App()
    }
}