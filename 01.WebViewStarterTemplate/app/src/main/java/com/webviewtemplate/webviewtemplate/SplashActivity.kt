package com.example.webviewstarter // MainActivity.kt ထဲက package နဲ့ တူအောင်ပြင်ပါ

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash_wall)

        Handler(Looper.getMainLooper()).postDelayed({
            setContentView(R.layout.activity_splash_dragon)

            Handler(Looper.getMainLooper()).postDelayed({
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }, 1500) // နဂါးပုံ 1.5 စက္ကန့်
        }, 1500) // မဟာတံတိုင်းပုံ 1.5 စက္ကန့်
    }
}
