package com.example.gymapp.controller

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.gymapp.R

class BienvenidaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bienvenida)

        // 1. Referenciamos el botón de crear cuenta por su ID
        val btnCreateAccount = findViewById<Button>(R.id.btnCreateAccount)

        // 2. Referenciamos el botón de login/ya tengo cuenta
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        // 3. Acción al hacer clic en "CREAR CUENTA"
        btnCreateAccount.setOnClickListener {
            // Nota: Cambia "RegistroActivity" por el nombre real de tu pantalla de registro si se llama diferente
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

        // 4. Acción al hacer clic en "YA TENGO CUENTA"
        btnLogin.setOnClickListener {
            // Aquí lo dirigimos a la pantalla de login que ya creaste (activity_login.xml)
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
    }
}