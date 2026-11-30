package com.xia.nicestartfinal

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class Signup : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            navigationBarStyle = SystemBarStyle.auto(
                Color.TRANSPARENT,
                Color.TRANSPARENT
            )
        )
        setContentView(R.layout.activity_signup)
    }

    fun openMain(v: View) {
        val intent = Intent(this@Signup, MainActivity::class.java)
        startActivity(intent)
    }

    fun openSignup(v: View) {
        val intent = Intent(this@Signup, MainActivity::class.java)
        startActivity(intent)
    }
}