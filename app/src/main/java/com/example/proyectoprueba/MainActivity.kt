package com.example.proyectoprueba


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {
    private lateinit var btnCarreras : Button
    private lateinit var btnAlumno : Button
    private lateinit var btnhorarios : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        IniciarComponentes()
        eventosClick()


    }


    fun IniciarComponentes(){
        btnAlumno = findViewById(R.id.btn_alumnos)
        btnhorarios = findViewById(R.id.btn_horarios)

    }
    fun  eventosClick(){


        btnAlumno.setOnClickListener {
            intent = Intent(this, AlumnosActivity::class.java)
            startActivity(intent)
        }
        btnhorarios.setOnClickListener {
            intent = Intent(this, horariosActivity::class.java)
            startActivity(intent)
        }


    }
}
