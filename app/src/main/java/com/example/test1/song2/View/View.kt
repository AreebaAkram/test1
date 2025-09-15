package com.example.test1.song2.View

interface Contract {
    interface View {
        fun showProgress()
        fun hideProgress()
        fun setString(string: String)
    }

    interface Model {
        interface OnFinishedListener {
            fun onFinished(string: String)
        }
        fun getNextSong(onFinishedListener: OnFinishedListener)
    }

    interface Presenter {
        fun onButtonClick()
        fun onDestroy()
    }
}