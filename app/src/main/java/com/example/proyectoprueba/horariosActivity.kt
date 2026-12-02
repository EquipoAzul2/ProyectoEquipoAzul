package com.example.proyectoprueba

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class horariosActivity : AppCompatActivity() {
    private lateinit var btnGuardar: Button
    private lateinit var  btnSalir: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_horarios)
        iniciarcomponentes()
        eventosclick()
    }
    fun iniciarcomponentes() {
        btnSalir = findViewById(R.id.btn_cancel)
        btnGuardar = findViewById(R.id.btn_save)
    }

    fun eventosclick() {
        btnSalir.setOnClickListener {
            Toast.makeText(this, "boton de cancelar",
                Toast.LENGTH_SHORT).show()
        }
         btnGuardar.setOnClickListener {
             Toast.makeText(this, "boton de guardado",
                 Toast.LENGTH_SHORT).show()
             this.finish()
         }





    }
}