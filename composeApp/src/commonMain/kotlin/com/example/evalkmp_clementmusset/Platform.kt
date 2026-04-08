package com.example.evalkmp_clementmusset

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform