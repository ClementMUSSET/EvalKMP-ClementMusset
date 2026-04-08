package com.example.evalkmp_clementmusset.fakes

import com.example.evalkmp_clementmusset.audio.SoundManager

class FakeSoundManager : SoundManager() {
    var playCount = 0
    override fun playSelectionSound() {
        playCount++
    }
}
