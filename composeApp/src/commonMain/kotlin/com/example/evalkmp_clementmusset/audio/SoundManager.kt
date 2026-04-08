package com.example.evalkmp_clementmusset.audio

/**
 * Gestionnaire de son déclenché lors de la sélection d'une location.
 *
 * Déclaré en `expect` car les APIs audio sont spécifiques à chaque plateforme :
 * Android utilise [android.media.ToneGenerator], Desktop utilise [javax.sound.sampled].
 * Instancié via Koin et injecté dans le ViewModel — jamais dans un Screen.
 */
expect open class SoundManager() {
    open fun playSelectionSound()
}
