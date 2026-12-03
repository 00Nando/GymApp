package com.example.gymapp.model.entity

data class Usuario(
    val id: String = "",
    val nombre: String = "",
    val correo: String = "",
    val contrasena: String = "", // Nuevo campo para el Login
    val edad: Int = 0,
    val pesoKg: Double = 0.0,
    val alturaCm: Double = 0.0,
    val objetivo: String = "", // Ej. "Hipertrofia", "Definición", "Fuerza"
    val fotoUrl: String? = null
)