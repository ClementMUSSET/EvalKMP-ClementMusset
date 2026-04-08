package com.example.evalkmp_clementmusset.audio

import android.media.AudioManager
import android.media.ToneGenerator

/**
 * Implémentation Android de [SoundManager] via [ToneGenerator].
 *
 * Choix de [ToneGenerator] plutôt que [android.media.MediaPlayer] : ne nécessite pas
 * de Context, ce qui évite de faire remonter le Context Android dans les couches internes.
 */
actual open class SoundManager actual constructor() {
    actual open fun playSelectionSound() {
        val toneGenerator = ToneGenerator(AudioManager.STREAM_NOTIFICATION, ToneGenerator.MAX_VOLUME)
        toneGenerator.startTone(ToneGenerator.TONE_PROP_BEEP, 150)
        // release() différé de 200ms : appeler release() immédiatement coupe le son
        // avant qu'il ait le temps de jouer (startTone est asynchrone).
        Thread {
            Thread.sleep(200)
            toneGenerator.release()
        }.start()
    }
}
