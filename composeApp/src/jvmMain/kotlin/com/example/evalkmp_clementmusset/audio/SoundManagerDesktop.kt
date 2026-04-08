package com.example.evalkmp_clementmusset.audio

import javax.sound.sampled.AudioFormat
import javax.sound.sampled.AudioSystem
import kotlin.math.sin

/**
 * Implémentation Desktop JVM de [SoundManager] via [javax.sound.sampled].
 *
 * Le son est généré programmatiquement (onde sinusoïdale) pour éviter toute dépendance
 * à un fichier audio externe — le JAR reste autonome.
 */
actual open class SoundManager actual constructor() {
    actual open fun playSelectionSound() {
        val sampleRate = 44100f
        val durationMs = 150
        val frequency = 880.0
        val numSamples = (sampleRate * durationMs / 1000).toInt()
        // 2 octets par échantillon (PCM 16 bits little-endian, mono)
        val buffer = ByteArray(numSamples * 2)

        for (i in 0 until numSamples) {
            val sample = (sin(2.0 * Math.PI * frequency * i / sampleRate) * Short.MAX_VALUE).toInt().toShort()
            buffer[i * 2] = (sample.toInt() and 0xFF).toByte()
            buffer[i * 2 + 1] = (sample.toInt() shr 8 and 0xFF).toByte()
        }

        val format = AudioFormat(sampleRate, 16, 1, true, false)
        val clip = AudioSystem.getClip()
        clip.open(format, buffer, 0, buffer.size)
        clip.start()
    }
}
