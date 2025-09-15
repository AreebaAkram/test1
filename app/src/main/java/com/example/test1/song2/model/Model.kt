package com.example.test1.song2.model

import android.os.Handler
import android.os.Looper
import com.example.test1.song2.View.Contract
import kotlin.random.Random

class Model : Contract.Model {
    private val songList = listOf(
        "Bohemian Rhapsody - Queen",
        "Imagine - John Lennon",
        "Hey Jude - The Beatles",
        "Smells Like Teen Spirit - Nirvana",
        "Sweet Child O' Mine - Guns N' Roses"
    )

    override fun getNextSong(onFinishedListener: Contract.Model.OnFinishedListener) {
        Handler(Looper.getMainLooper()).postDelayed({
            onFinishedListener.onFinished(getRandomSong())
        }, 1200)
    }

    private fun getRandomSong(): String {
        return songList[Random.nextInt(songList.size)]
    }
}
