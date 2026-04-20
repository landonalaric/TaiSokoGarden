package com.example.taisokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //find our views
        val signIn = findViewById<Button>(R.id.signin)
        signIn.setOnClickListener {
            //intent to the signin Activity
            val signInIntent = Intent(applicationContext, Signin::class.java)
            startActivity(signInIntent)
        }
        val signUp = findViewById<Button>(R.id.signup)
        signUp.setOnClickListener {
            //intent to the signup Activity
            val signUpIntent = Intent(applicationContext, Signup::class.java)
            startActivity(signUpIntent)
        }
        val aboutBtn = findViewById<Button>(R.id.about)
        aboutBtn.setOnClickListener {
            //intent to the aboutActivity
            val aboutIntent = Intent(applicationContext, AboutActivity::class.java)
            startActivity(aboutIntent)
        }

        //find our views
        val progressbar = findViewById<ProgressBar>(R.id.progressbar)
        val recyclerView = findViewById<RecyclerView>(R.id.recycleview)

        // defne url
        val url ="https://landonalaric.alwaysdata.net/api/get_product_details"

        //We need to access load product function from ApiHelper Class
        val helper = ApiHelper(applicationContext)
        helper.loadProducts(url, recyclerView, progressbar)

        val speechToText = findViewById<Button>(R.id.speechToText)
        speechToText.setOnClickListener {
            //intent to the speech to text Activity
            val speechToTextIntent = Intent(applicationContext, SpeechToText::class.java)
            startActivity(speechToTextIntent)
        }
    }

    }



