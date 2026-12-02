package com.xia.nicestartfinal

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import coil.load

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val mBack = findViewById<ImageView>(R.id.backView)

        // USO DE COIL
        mBack?.load("https://images.pexels.com/photos/13344261/pexels-photo-13344261.jpeg?cs=srgb&dl=pexels-phsantiagoluna-13344261.jpg&fm=jpg") {
            crossfade(true)
            crossfade(1000) // Duración de la transición
            placeholder(R.color.teal_200) // Color o imagen de espera
            error(android.R.drawable.stat_notify_error) // Imagen si falla la carga
        }
    }

    fun openMain(v: View) {

    }

    fun openSignup(v: View) {
        val intent = Intent(this, Signup::class.java)
        startActivity(intent)
    }
}