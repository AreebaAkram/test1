package com.example.test1.CircleGame

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.view.View
import kotlin.random.Random

class GameView(context : Context, val radius : Float ): View(context) {

    private val paint = Paint()

    private var x = radius
    private var y = radius

    var score = 0

    fun drawCircleAtRandomPosition(){
        x = Random.nextDouble(radius.toDouble(), (width - radius).toDouble()).toFloat()
        y = Random.nextDouble(radius.toDouble(), (height - radius).toDouble()).toFloat()
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        canvas.drawCircle(x, y, radius, paint)

    }

}