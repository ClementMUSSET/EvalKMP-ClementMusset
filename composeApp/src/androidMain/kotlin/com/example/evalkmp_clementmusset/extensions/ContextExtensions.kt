package com.example.evalkmp_clementmusset.extensions

import android.content.Context
import com.example.evalkmp_clementmusset.audio.SoundManager

/**
 * Crée et retourne un SoundManager initialisé avec ce Context.
 * Évite de faire remonter le Context dans les couches internes.
 */
fun Context.createSoundManager(): SoundManager = SoundManager()
