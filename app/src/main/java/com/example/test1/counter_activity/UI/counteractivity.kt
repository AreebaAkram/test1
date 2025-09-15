package com.example.test1.counter_activity.UI

import com.example.test1.counter_activity.model.systemstate
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.test1.R

class counteractivity : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.counteractivity)

        val count_ref : TextView = findViewById(R.id.count)
        val btn_ref : Button = findViewById(R.id.button)

        btn_ref.setOnClickListener{
            systemstate.countstate++
            count_ref.text = systemstate.countstate.toString()
        }
    }
}