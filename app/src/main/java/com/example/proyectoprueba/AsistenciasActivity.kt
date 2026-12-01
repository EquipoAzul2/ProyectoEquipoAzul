package com.example.proyectoprueba

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AsistenciasActivity : AppCompatActivity() {

    private lateinit var btnCancelar: Button
    private lateinit var btnSave : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_asistencias)
        enableEdgeToEdge()

        iniciarComponentes()
        eventosClic()
    }

    fun iniciarComponentes(){

        btnCancelar = findViewById(R.id.btn_cancel)
        btnSave = findViewById(R.id.btn_save)
    }

    fun eventosClic(){
        btnCancelar.setOnClickListener{
            Toast.makeText(
                this,
                "boton de cancelar",
                Toast.LENGTH_SHORT
            ).show()
        }

        btnSave.setOnClickListener{
            Toast.makeText(
                this,
                "boton de guardar",
                Toast.LENGTH_SHORT
            ).show()
            this.finish()
        }
    }
}



