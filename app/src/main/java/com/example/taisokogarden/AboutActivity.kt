package com.example.taisokogarden

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AboutActivity : AppCompatActivity() {
    lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_about)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //find our views
        val txtAbout = findViewById<TextView>(R.id.tv_about)
        val speakBtn = findViewById<TextView>(R.id.btn_speak)

        //create tts object check if tts is available
        tts = TextToSpeech(this) {
            if (it == TextToSpeech.SUCCESS) {
                tts.language = java.util.Locale.UK
            }
        }
        //click listener for the speak button
        speakBtn.setOnClickListener {
            val toSpeak = txtAbout.text.toString()
            tts.speak(toSpeak, TextToSpeech.QUEUE_FLUSH, null)
        }
    }

    //stop tss from speaking if app is closed
    override fun onDestroy() {
        super.onDestroy()
        tts.stop()
        tts.shutdown()
    }
}
