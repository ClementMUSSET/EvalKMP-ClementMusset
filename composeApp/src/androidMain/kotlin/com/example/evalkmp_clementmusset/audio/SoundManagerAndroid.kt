package com.example.evalkmp_clementmusset.audio

import android.media.AudioManager
import android.media.ToneGenerator

actual open class SoundManager actual constructor() {
    actual open fun playSelectionSound() {
        val toneGenerator = ToneGenerator(AudioManager.STREAM_NOTIFICATION, ToneGenerator.MAX_VOLUME)
        toneGenerator.startTone(ToneGenerator.TONE_PROP_BEEP, 150)
        Thread {
            Thread.sleep(200)
            toneGenerator.release()
        }.start()
    }
}
