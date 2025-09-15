package com.example.test1.song2.presenter

import com.example.test1.song2.View.Contract
import com.example.test1.song2.model.Model

object PresenterFactory {
    fun providePresenter(view: Contract.View): Contract.Presenter {
        val model = Model()
        return Presenter(view, model)
    }
}