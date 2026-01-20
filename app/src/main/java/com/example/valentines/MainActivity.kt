package com.example.valentines

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var usersName: TextView
    private lateinit var crushesName: TextView

    private lateinit var myHeartImage: ImageView
    private lateinit var myButton: Button
    private lateinit var question: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        myHeartImage=findViewById(R.id.heartView)
        question=findViewById(R.id.question)
        myButton=findViewById(R.id.submitButton)
        usersName=findViewById(R.id.yourName)
        crushesName=findViewById(R.id.theirName)

        myButton.setOnClickListener {
           myHeartImage.visibility=View.VISIBLE
            myButton.visibility= View.INVISIBLE
            usersName.visibility= View.INVISIBLE
            crushesName.visibility= View.INVISIBLE

            question.text="\n\n${usersName.text} \n+ \n${crushesName.text}: \n\n\nCompatability = 100%"
            myHeartImage.visibility=View.VISIBLE
        }

    }
}