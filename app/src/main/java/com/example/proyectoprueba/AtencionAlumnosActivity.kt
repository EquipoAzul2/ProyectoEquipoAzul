package com.example.proyectoprueba

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AtencionAlumnosActivity : AppCompatActivity() {
    private lateinit var btnCancelar : Button
    private lateinit var btnSave : Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    fun iniciarComponentes(){

        btnCancelar = findViewById(R.id.btn_cancel)
        btnSave = findViewById(R.id.btn_save)
    }

    fun eventosClic(){
        btnCancelar.setOnClickListener {
            Toast.makeText(this,"Boton cancelar", Toast.LENGTH_SHORT).show()
        }

        btnSave.setOnClickListener {
            Toast.makeText(this, "Guardar", Toast.LENGTH_SHORT).show()
        }
    }
}