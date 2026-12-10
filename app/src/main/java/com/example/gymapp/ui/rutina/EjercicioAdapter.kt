package com.example.gymapp.ui.rutina

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.gymapp.R
import com.example.gymapp.model.EjercicioItem

class EjercicioAdapter(
    private val ejercicios: MutableList<EjercicioItem>,
    private val onToggleCompletado: (Int, EjercicioItem) -> Unit
) : RecyclerView.Adapter<EjercicioAdapter.EjercicioViewHolder>() {

    inner class EjercicioViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val viewLeftAccent: View = view.findViewById(R.id.viewLeftAccent)
        val tvNumero: TextView = view.findViewById(R.id.tvNumero)
        val tvSeries: TextView = view.findViewById(R.id.tvSeries)
        val tvNombreEjercicio: TextView = view.findViewById(R.id.tvNombreEjercicio)
        val btnCheck: ImageButton = view.findViewById(R.id.btnCheck)
        val tvReps: TextView = view.findViewById(R.id.tvReps)
        val tvPeso: TextView = view.findViewById(R.id.tvPeso)
        val tvDescanso: TextView = view.findViewById(R.id.tvDescanso)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EjercicioViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_ejercicio, parent, false)
        return EjercicioViewHolder(view)
    }

    override fun onBindViewHolder(holder: EjercicioViewHolder, position: Int) {
        val item = ejercicios[position]
        val context = holder.itemView.context

        holder.tvNumero.text = item.numero
        holder.tvSeries.text = "${item.series} SERIES"
        holder.tvNombreEjercicio.text = item.nombre
        holder.tvReps.text = item.reps.toString()
        holder.tvPeso.text = item.pesoKg.toString()
        holder.tvDescanso.text = "${item.descansoSegundos}s"

        if (item.completado) {
            holder.viewLeftAccent.setBackgroundColor(
                ContextCompat.getColor(context, R.color.lime_accent)
            )
            holder.btnCheck.setBackgroundResource(R.drawable.bg_check_done)
            holder.btnCheck.setColorFilter(
                ContextCompat.getColor(context, R.color.text_primary)
            )
        } else {
            holder.viewLeftAccent.setBackgroundColor(
                ContextCompat.getColor(context, android.R.color.transparent)
            )
            holder.btnCheck.setBackgroundResource(R.drawable.bg_check_pending)
            holder.btnCheck.setColorFilter(
                ContextCompat.getColor(context, R.color.text_muted)
            )
        }

        holder.btnCheck.setOnClickListener {
            item.completado = !item.completado
            notifyItemChanged(position)
            onToggleCompletado(position, item)
        }
    }

    override fun getItemCount(): Int = ejercicios.size
}