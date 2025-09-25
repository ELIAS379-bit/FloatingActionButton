package com.example.floatingactionbutton

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.Button
import android.widget.Toast
import android.content.Intent
import android.view.MenuItem
import android.widget.PopupMenu
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private val data = ArrayList<Alumno>()
    private lateinit var adapter: AlumnoAdapter
    private lateinit var recyclerview: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerview = findViewById(R.id.recyclerPersonas)
        recyclerview.layoutManager = LinearLayoutManager(this)

        // URL de la imagen de la práctica anterior para todos los alumnos
        val imagenUniforme = "https://i.pinimg.com/236x/e0/b8/3e/e0b83e84afe193922892917ddea28109.jpg"

        // Inicializa la lista con los alumnos usando la misma imagen
        data.add(Alumno("José Nabor", "20101545", "jmorfin@ucol.mx", imagenUniforme))
        data.add(Alumno("Luis Pedro", "20102030", "lpedro@ucol.mx", imagenUniforme))
        data.add(Alumno("Carlos Enrique", "20111646", "cenrique@ucol.mx", imagenUniforme))
        data.add(Alumno("Cesar Josue", "20124020", "cjosue@ucol.mx", imagenUniforme))
        data.add(Alumno("Antonio de Jesús", "20112356", "adesus@ucol.mx", imagenUniforme))

        adapter = AlumnoAdapter(this, data, object : AlumnoAdapter.OptionsMenuClickListener {
            override fun onOptionsMenuClicked(position: Int) {
                itemOptionsMenu(position)
            }
        })
        recyclerview.adapter = adapter

        // Recibe los datos de MainActivityNuevo
        val parExtra = intent.extras
        val msje = parExtra?.getString("mensaje")
        val nombre = parExtra?.getString("nombre")
        val cuenta = parExtra?.getString("cuenta")
        val correo = parExtra?.getString("correo")

        // Lógica para insertar un nuevo alumno
        if (msje == "nuevo") {
            if (nombre != null && cuenta != null && correo != null) {
                val newAlumno = Alumno(nombre, cuenta, correo, imagenUniforme)
                data.add(newAlumno)
                adapter.notifyItemInserted(data.size - 1)
                Toast.makeText(this, "Alumno agregado con éxito.", Toast.LENGTH_SHORT).show()
            }
        }

        // Lógica para editar un alumno
        if (msje == "edit") {
            val idAlum = parExtra?.getInt("idA")
            if (idAlum != null && idAlum != -1) {
                if (nombre != null && cuenta != null && correo != null) {
                    val updatedAlumno = Alumno(nombre, cuenta, correo, imagenUniforme)
                    data[idAlum] = updatedAlumno
                    adapter.notifyItemChanged(idAlum)
                    Toast.makeText(this, "Alumno editado con éxito.", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // Configura el botón para ir a MainActivityNuevo
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        btnAdd.setOnClickListener {
            val intent = Intent(this, MainActivityNuevo::class.java)
            startActivity(intent)
        }
    }

    private fun itemOptionsMenu(position: Int) {
        val popupMenu = PopupMenu(this, recyclerview.findViewHolderForAdapterPosition(position)?.itemView?.findViewById(R.id.textViewOptions))
        popupMenu.inflate(R.menu.options_menu)

        popupMenu.setOnMenuItemClickListener { item: MenuItem? ->
            when (item?.itemId) {
                R.id.borrar -> {
                    data.removeAt(position)
                    adapter.notifyItemRemoved(position)
                    Toast.makeText(this, "Alumno eliminado.", Toast.LENGTH_SHORT).show()
                    return@setOnMenuItemClickListener true
                }
                R.id.editar -> {
                    val alumno = data[position]
                    val intent = Intent(this, MainActivityNuevo::class.java)
                    intent.putExtra("mensaje", "edit")
                    intent.putExtra("nombre", alumno.nombre)
                    intent.putExtra("cuenta", alumno.cuenta)
                    intent.putExtra("correo", alumno.correo)
                    intent.putExtra("idA", position)
                    startActivity(intent)
                    return@setOnMenuItemClickListener true
                }
            }
            false
        }
        popupMenu.show()
    }
}