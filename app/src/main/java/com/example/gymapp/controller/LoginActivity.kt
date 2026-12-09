package com.example.gymapp.controller

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.gymapp.R
import com.example.gymapp.model.entity.Usuario

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val btnCreateAccount = findViewById<Button>(R.id.btnCreateAccount)

        btnCreateAccount.setOnClickListener {
            val correo = etEmail.text.toString().trim()
            val nombreExtraido = correo.substringBefore("@")
                .replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }

            val usuario = Usuario(
                nombre = nombreExtraido,
                correo = correo
            )

            val intent = Intent(this, HomeActivity::class.java).apply {
                putExtra("USUARIO_OBJ", usuario)
            }
            startActivity(intent)
            finish()
        }
    }
}