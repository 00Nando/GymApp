package com.example.gymapp.model.entity

data class Ejercicio(
    val id: String = "",
    val rutinaId: String = "", // Llave foránea que conecta con Rutina.id
    val nombre: String = "", // Ej. "Press de banca"
    val grupoMuscular: String = "", // Ej. "Pecho", "Espalda", "Pierna"
    val series: Int = 0,
    val repeticiones: Int = 0,
    val pesoKg: Double = 0.0,
    val descansoSegundos: Int = 60,
    val notas: String = "", // Ej. "Controlar la bajada"
    val imagenUrl: String? = null
)