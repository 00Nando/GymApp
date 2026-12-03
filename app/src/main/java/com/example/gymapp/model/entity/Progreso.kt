package com.example.gymapp.model.entity

data class Progreso(val id: String = "",
                    val usuarioId: String = "",
                    val fecha: String = "",
                    val pesoCorporalKg: Double = 0.0,
                    val porcentajeGrasa: Double? = null)