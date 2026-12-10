package com.example.gymapp.controller

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.gymapp.R
import com.example.gymapp.model.database.GymDatabaseHelper
import com.example.gymapp.model.entity.Usuario

class LoginActivity : AppCompatActivity() {

    private lateinit var db: GymDatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        db = GymDatabaseHelper(this)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnContinuar = findViewById<Button>(R.id.btnCreateAccount)

        btnContinuar.setOnClickListener {
            val correo = etEmail.text.toString().trim()
            val contrasena = etPassword.text.toString()

            // 1. Validaciones básicas
            if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                etEmail.error = "Escribe un correo válido"
                return@setOnClickListener
            }
            if (contrasena.length < 4) {
                etPassword.error = "Mínimo 4 caracteres"
                return@setOnClickListener
            }

            // 2. Si el correo ya existe -> iniciar sesión; si no -> crear cuenta
            val usuario: Usuario? = if (db.existeCorreo(correo)) {
                db.iniciarSesion(correo, contrasena).also {
                    if (it == null) etPassword.error = "Contraseña incorrecta"
                }
            } else {
                val nombre = correo.substringBefore("@")
                    .replaceFirstChar { c -> c.titlecase() }
                val nuevo = Usuario(nombre = nombre, correo = correo, contrasena = contrasena)
                if (db.registrarUsuario(nuevo)) {
                    Toast.makeText(this, "Cuenta creada", Toast.LENGTH_SHORT).show()
                    db.iniciarSesion(correo, contrasena)
                } else {
                    Toast.makeText(this, "No se pudo crear la cuenta", Toast.LENGTH_SHORT).show()
                    null
                }
            }

            // 3. Navegar al Home solo si hay usuario válido
            if (usuario != null) {
                val intent = Intent(this, HomeActivity::class.java).apply {
                    putExtra(HomeActivity.EXTRA_USUARIO, usuario)
                    // Limpia la pila para que "atrás" no regrese al login/bienvenida
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                }
                startActivity(intent)
                finish()
            }
        }
    }
}
