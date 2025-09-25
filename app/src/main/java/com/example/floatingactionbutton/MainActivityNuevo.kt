package com.example.floatingactionbutton

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import com.example.floatingactionbutton.databinding.ActivityMainNuevoBinding

class MainActivityNuevo : AppCompatActivity() {

    private lateinit var binding: ActivityMainNuevoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainNuevoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val extras = intent.extras
        val msje = extras?.getString("mensaje")
        val idAlum = extras?.getInt("idA", -1)

        if (msje == "edit") {
            binding.txtNombre.setText(extras?.getString("nombre"))
            binding.txtCuenta.setText(extras?.getString("cuenta"))
            binding.txtCorreo.setText(extras?.getString("correo"))
            binding.txtDato.text = "Modificar alumno"
        }

        binding.btnGuardar.setOnClickListener {
            val txtNom = binding.txtNombre.text.toString()
            val txtCue = binding.txtCuenta.text.toString()
            val txtCorr = binding.txtCorreo.text.toString()

            if (msje == "edit" && idAlum != -1) {
                val intento2 = Intent(this, MainActivity::class.java)
                intento2.putExtra("mensaje", "edit")
                intento2.putExtra("nombre", txtNom)
                intento2.putExtra("cuenta", txtCue)
                intento2.putExtra("correo", txtCorr)
                intento2.putExtra("idA", idAlum)
                startActivity(intento2)
            } else {
                val intento2 = Intent(this, MainActivity::class.java)
                intento2.putExtra("mensaje", "nuevo")
                intento2.putExtra("nombre", txtNom)
                intento2.putExtra("cuenta", txtCue)
                intento2.putExtra("correo", txtCorr)
                startActivity(intento2)
            }
        }
    }
}