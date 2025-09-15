package com.example.test1.song2.presenter

import com.example.test1.song2.View.Contract

class Presenter(
    private var mainView: Contract.View?,
    private val model: Contract.Model
) : Contract.Presenter, Contract.Model.OnFinishedListener {

    override fun onButtonClick() {
        mainView?.showProgress()
        model.getNextSong(this)
    }

    override fun onDestroy() {
        mainView = null
    }

    override fun onFinished(string: String) {
        mainView?.apply {
            setString(string)
            hideProgress()
        }
    }
}
