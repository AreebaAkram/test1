package com.example.test1.add_in_list.main

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.test1.R
import android.util.Log
import android.widget.Toast
import android.content.Intent
import com.example.test1.to_do_list.main.todolist

class addinlist : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tag = "MainActivity"
        Log.e(tag, "onCreate: function called ")
        setContentView(R.layout.add_in_list)

        val actualtxt : String = "yoga"
        val edit_text : EditText = findViewById(R.id.textfield)
        val button : Button = findViewById(R.id.button)
        button.setOnClickListener {
            val entered_activity : String = edit_text.getText().toString()
            Log.e(tag, "added successfully ")
            Toast.makeText(this, "activity added successfully", Toast.LENGTH_SHORT).show()

            val todolistintent = Intent(this, todolist :: class.java)
            todolistintent.putExtra("activity" , actualtxt)
            startActivity(todolistintent)
            finish()
        }
    }
}