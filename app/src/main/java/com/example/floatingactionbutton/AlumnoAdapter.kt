package com.example.floatingactionbutton

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class AlumnoAdapter(private val context: Context, private val listAlumnos: List<Alumno>, private val optionsMenuClickListener: OptionsMenuClickListener) :
    RecyclerView.Adapter<AlumnoAdapter.ViewHolder>() {

    interface OptionsMenuClickListener {
        fun onOptionsMenuClicked(position: Int)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_personas, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val itemsViewModel = listAlumnos[position]
        Glide.with(context).load(itemsViewModel.imagen).into(holder.imgFoto)
        holder.nombre.text = itemsViewModel.nombre
        holder.numCuenta.text = itemsViewModel.cuenta
        holder.correo.text = itemsViewModel.correo
        holder.textViewOptions.setOnClickListener {
            optionsMenuClickListener.onOptionsMenuClicked(position)
        }
    }

    override fun getItemCount(): Int {
        return listAlumnos.size
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgFoto: ImageView = itemView.findViewById(R.id.imgPersona)
        val nombre: TextView = itemView.findViewById(R.id.tvNombre)
        val numCuenta: TextView = itemView.findViewById(R.id.tvCuenta)
        val correo: TextView = itemView.findViewById(R.id.tvCorreo)
        val textViewOptions: TextView = itemView.findViewById(R.id.textViewOptions)
    }
}