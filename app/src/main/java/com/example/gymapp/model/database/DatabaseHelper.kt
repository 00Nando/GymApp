package com.example.gymapp.model.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.gymapp.model.entity.Ejercicio
import com.example.gymapp.model.entity.Progreso
import com.example.gymapp.model.entity.Rutina
import com.example.gymapp.model.entity.Usuario
import java.util.UUID

class GymDatabaseHelper(context: Context) : SQLiteOpenHelper(
    context,
    DATABASE_NAME,
    null,
    DATABASE_VERSION
) {

    companion object {
        private const val DATABASE_NAME = "gymapp.db"
        private const val DATABASE_VERSION = 2

        const val TABLE_USUARIO = "usuario"
        const val TABLE_RUTINA = "rutina"
        const val TABLE_EJERCICIO = "ejercicio"
        const val TABLE_PROGRESO = "progreso"
    }

    override fun onConfigure(db: SQLiteDatabase) {
        super.onConfigure(db)
        db.setForeignKeyConstraintsEnabled(true)
    }

    override fun onCreate(db: SQLiteDatabase) {
        // 1. Tabla Usuario
        val createTableUsuario = """
            CREATE TABLE $TABLE_USUARIO (
                id TEXT PRIMARY KEY,
                nombre TEXT NOT NULL,
                correo TEXT UNIQUE NOT NULL,
                contrasena TEXT NOT NULL,
                edad INTEGER DEFAULT 0,
                pesoKg REAL DEFAULT 0.0,
                alturaCm REAL DEFAULT 0.0,
                objetivo TEXT,
                fotoUrl TEXT
            )
        """.trimIndent()

        // 2. Tabla Rutina
        val createTableRutina = """
            CREATE TABLE $TABLE_RUTINA (
                id TEXT PRIMARY KEY,
                usuarioId TEXT NOT NULL,
                nombre TEXT NOT NULL,
                diaSemana TEXT,
                duracionEstimadaMin INTEGER DEFAULT 45,
                FOREIGN KEY (usuarioId) REFERENCES $TABLE_USUARIO(id) ON DELETE CASCADE
            )
        """.trimIndent()

        // 3. Tabla Ejercicio
        val createTableEjercicio = """
            CREATE TABLE $TABLE_EJERCICIO (
                id TEXT PRIMARY KEY,
                rutinaId TEXT NOT NULL,
                nombre TEXT NOT NULL,
                grupoMuscular TEXT,
                series INTEGER DEFAULT 0,
                repeticiones INTEGER DEFAULT 0,
                pesoKg REAL DEFAULT 0.0,
                descansoSegundos INTEGER DEFAULT 60,
                notas TEXT,
                imagenUrl TEXT,
                FOREIGN KEY (rutinaId) REFERENCES $TABLE_RUTINA(id) ON DELETE CASCADE
            )
        """.trimIndent()

        // 4. Tabla Progreso
        val createTableProgreso = """
            CREATE TABLE $TABLE_PROGRESO (
                id TEXT PRIMARY KEY,
                usuarioId TEXT NOT NULL,
                fecha TEXT NOT NULL,
                pesoCorporalKg REAL DEFAULT 0.0,
                porcentajeGrasa REAL,
                FOREIGN KEY (usuarioId) REFERENCES $TABLE_USUARIO(id) ON DELETE CASCADE
            )
        """.trimIndent()

        db.execSQL(createTableUsuario)
        db.execSQL(createTableRutina)
        db.execSQL(createTableEjercicio)
        db.execSQL(createTableProgreso)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_PROGRESO")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_EJERCICIO")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_RUTINA")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USUARIO")
        onCreate(db)
    }

    // ==========================================
    // MÉTODOS CRUD: USUARIO (AUTENTICACIÓN)
    // ==========================================

    fun registrarUsuario(usuario: Usuario): Boolean {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            val idFinal = usuario.id.ifEmpty { UUID.randomUUID().toString() }
            put("id", idFinal)
            put("nombre", usuario.nombre)
            put("correo", usuario.correo)
            put("contrasena", usuario.contrasena)
            put("edad", usuario.edad)
            put("pesoKg", usuario.pesoKg)
            put("alturaCm", usuario.alturaCm)
            put("objetivo", usuario.objetivo)
            put("fotoUrl", usuario.fotoUrl)
        }

        val resultado = db.insert(TABLE_USUARIO, null, values)
        db.close()
        return resultado != -1L
    }

    fun iniciarSesion(correo: String, contrasena: String): Usuario? {
        val db = this.readableDatabase
        val query = "SELECT * FROM $TABLE_USUARIO WHERE correo = ? AND contrasena = ?"
        val cursor = db.rawQuery(query, arrayOf(correo, contrasena))

        var usuarioEncontrado: Usuario? = null

        if (cursor.moveToFirst()) {
            usuarioEncontrado = Usuario(
                id = cursor.getString(cursor.getColumnIndexOrThrow("id")),
                nombre = cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                correo = cursor.getString(cursor.getColumnIndexOrThrow("correo")),
                contrasena = cursor.getString(cursor.getColumnIndexOrThrow("contrasena")),
                edad = cursor.getInt(cursor.getColumnIndexOrThrow("edad")),
                pesoKg = cursor.getDouble(cursor.getColumnIndexOrThrow("pesoKg")),
                alturaCm = cursor.getDouble(cursor.getColumnIndexOrThrow("alturaCm")),
                objetivo = cursor.getString(cursor.getColumnIndexOrThrow("objetivo")) ?: "",
                fotoUrl = cursor.getString(cursor.getColumnIndexOrThrow("fotoUrl"))
            )
        }

        cursor.close()
        db.close()
        return usuarioEncontrado
    }

    fun existeCorreo(correo: String): Boolean {
        val db = this.readableDatabase
        val query = "SELECT id FROM $TABLE_USUARIO WHERE correo = ?"
        val cursor = db.rawQuery(query, arrayOf(correo))
        val existe = cursor.count > 0
        cursor.close()
        db.close()
        return existe
    }

    // ==========================================
    // MÉTODOS CRUD: RUTINA
    // ==========================================

    fun insertarRutina(rutina: Rutina): Boolean {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            val idFinal = rutina.id.ifEmpty { UUID.randomUUID().toString() }
            put("id", idFinal)
            put("usuarioId", rutina.usuarioId)
            put("nombre", rutina.nombre)
            put("diaSemana", rutina.diaSemana)
            put("duracionEstimadaMin", rutina.duracionEstimadaMin)
        }
        val resultado = db.insert(TABLE_RUTINA, null, values)
        db.close()
        return resultado != -1L
    }

    fun obtenerRutinasPorUsuario(usuarioId: String): List<Rutina> {
        val listaRutinas = mutableListOf<Rutina>()
        val db = this.readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_RUTINA WHERE usuarioId = ?",
            arrayOf(usuarioId)
        )

        if (cursor.moveToFirst()) {
            do {
                val idRutina = cursor.getString(cursor.getColumnIndexOrThrow("id"))
                val ejerciciosDeRutina = obtenerEjerciciosPorRutina(idRutina)

                val rutina = Rutina(
                    id = idRutina,
                    usuarioId = cursor.getString(cursor.getColumnIndexOrThrow("usuarioId")),
                    nombre = cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                    diaSemana = cursor.getString(cursor.getColumnIndexOrThrow("diaSemana")) ?: "",
                    duracionEstimadaMin = cursor.getInt(cursor.getColumnIndexOrThrow("duracionEstimadaMin")),
                    ejercicios = ejerciciosDeRutina
                )
                listaRutinas.add(rutina)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return listaRutinas
    }

    fun actualizarRutina(rutina: Rutina): Boolean {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put("nombre", rutina.nombre)
            put("diaSemana", rutina.diaSemana)
            put("duracionEstimadaMin", rutina.duracionEstimadaMin)
        }
        val filasAfectadas = db.update(TABLE_RUTINA, values, "id = ?", arrayOf(rutina.id))
        db.close()
        return filasAfectadas > 0
    }

    fun eliminarRutina(rutinaId: String): Boolean {
        val db = this.writableDatabase
        val filasAfectadas = db.delete(TABLE_RUTINA, "id = ?", arrayOf(rutinaId))
        db.close()
        return filasAfectadas > 0
    }

    // ==========================================
    // MÉTODOS CRUD: EJERCICIO
    // ==========================================

    fun insertarEjercicio(ejercicio: Ejercicio): Boolean {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            val idFinal = ejercicio.id.ifEmpty { UUID.randomUUID().toString() }
            put("id", idFinal)
            put("rutinaId", ejercicio.rutinaId)
            put("nombre", ejercicio.nombre)
            put("grupoMuscular", ejercicio.grupoMuscular)
            put("series", ejercicio.series)
            put("repeticiones", ejercicio.repeticiones)
            put("pesoKg", ejercicio.pesoKg)
            put("descansoSegundos", ejercicio.descansoSegundos)
            put("notas", ejercicio.notas)
            put("imagenUrl", ejercicio.imagenUrl)
        }
        val resultado = db.insert(TABLE_EJERCICIO, null, values)
        db.close()
        return resultado != -1L
    }

    fun obtenerEjerciciosPorRutina(rutinaId: String): List<Ejercicio> {
        val listaEjercicios = mutableListOf<Ejercicio>()
        val db = this.readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_EJERCICIO WHERE rutinaId = ?",
            arrayOf(rutinaId)
        )

        if (cursor.moveToFirst()) {
            do {
                val ejercicio = Ejercicio(
                    id = cursor.getString(cursor.getColumnIndexOrThrow("id")),
                    rutinaId = cursor.getString(cursor.getColumnIndexOrThrow("rutinaId")),
                    nombre = cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                    grupoMuscular = cursor.getString(cursor.getColumnIndexOrThrow("grupoMuscular")) ?: "",
                    series = cursor.getInt(cursor.getColumnIndexOrThrow("series")),
                    repeticiones = cursor.getInt(cursor.getColumnIndexOrThrow("repeticiones")),
                    pesoKg = cursor.getDouble(cursor.getColumnIndexOrThrow("pesoKg")),
                    descansoSegundos = cursor.getInt(cursor.getColumnIndexOrThrow("descansoSegundos")),
                    notas = cursor.getString(cursor.getColumnIndexOrThrow("notas")) ?: "",
                    imagenUrl = cursor.getString(cursor.getColumnIndexOrThrow("imagenUrl"))
                )
                listaEjercicios.add(ejercicio)
            } while (cursor.moveToNext())
        }

        cursor.close()
        return listaEjercicios
    }

    fun actualizarEjercicio(ejercicio: Ejercicio): Boolean {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put("nombre", ejercicio.nombre)
            put("grupoMuscular", ejercicio.grupoMuscular)
            put("series", ejercicio.series)
            put("repeticiones", ejercicio.repeticiones)
            put("pesoKg", ejercicio.pesoKg)
            put("descansoSegundos", ejercicio.descansoSegundos)
            put("notas", ejercicio.notas)
            put("imagenUrl", ejercicio.imagenUrl)
        }
        val filasAfectadas = db.update(TABLE_EJERCICIO, values, "id = ?", arrayOf(ejercicio.id))
        db.close()
        return filasAfectadas > 0
    }

    fun eliminarEjercicio(ejercicioId: String): Boolean {
        val db = this.writableDatabase
        val filasAfectadas = db.delete(TABLE_EJERCICIO, "id = ?", arrayOf(ejercicioId))
        db.close()
        return filasAfectadas > 0
    }

    // ==========================================
    // MÉTODOS CRUD: PROGRESO
    // ==========================================

    fun insertarProgreso(progreso: Progreso): Boolean {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            val idFinal = progreso.id.ifEmpty { UUID.randomUUID().toString() }
            put("id", idFinal)
            put("usuarioId", progreso.usuarioId)
            put("fecha", progreso.fecha)
            put("pesoCorporalKg", progreso.pesoCorporalKg)
            if (progreso.porcentajeGrasa != null) {
                put("porcentajeGrasa", progreso.porcentajeGrasa)
            } else {
                putNull("porcentajeGrasa")
            }
        }
        val resultado = db.insert(TABLE_PROGRESO, null, values)
        db.close()
        return resultado != -1L
    }

    fun obtenerProgresoPorUsuario(usuarioId: String): List<Progreso> {
        val listaProgreso = mutableListOf<Progreso>()
        val db = this.readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_PROGRESO WHERE usuarioId = ? ORDER BY fecha DESC",
            arrayOf(usuarioId)
        )

        if (cursor.moveToFirst()) {
            do {
                val indexGrasa = cursor.getColumnIndexOrThrow("porcentajeGrasa")
                val grasa = if (cursor.isNull(indexGrasa)) null else cursor.getDouble(indexGrasa)

                val progreso = Progreso(
                    id = cursor.getString(cursor.getColumnIndexOrThrow("id")),
                    usuarioId = cursor.getString(cursor.getColumnIndexOrThrow("usuarioId")),
                    fecha = cursor.getString(cursor.getColumnIndexOrThrow("fecha")),
                    pesoCorporalKg = cursor.getDouble(cursor.getColumnIndexOrThrow("pesoCorporalKg")),
                    porcentajeGrasa = grasa
                )
                listaProgreso.add(progreso)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return listaProgreso
    }

    fun eliminarProgreso(progresoId: String): Boolean {
        val db = this.writableDatabase
        val filasAfectadas = db.delete(TABLE_PROGRESO, "id = ?", arrayOf(progresoId))
        db.close()
        return filasAfectadas > 0
    }
}