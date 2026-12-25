package com.upea.holamundo

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Recuperacion de componentes visuales
        val saludo = findViewById<TextView>(R.id.tv_saludo)
        val nombre = findViewById<EditText>(R.id.et_nombre)
        val edad = findViewById<EditText>(R.id.et_edad)
        val registrar = findViewById<Button>(R.id.btn_registrar)
        val reiniciarRegistro = findViewById<Button>(R.id.btn_reiniciar)
        val registro = findViewById<TextView>(R.id.tv_registro)

        registrar.setOnClickListener {
            val nombreIngresado = nombre.text.toString().trim()
            val edadIngresado = edad.text.toString().toIntOrNull()


            if(nombreIngresado.isEmpty() || edadIngresado == null || edadIngresado <= 0){
                Toast.makeText(this, "Ingrese un nombre y una edad válida", Toast.LENGTH_SHORT).show()
            }

            // Mostramos los datos registrados
            registro.text = """
                Colegio: Holanda
                Nombre: $nombreIngresado
                Edad: $edadIngresado
            """.trimIndent()
            Toast.makeText(this, "Registro exitoso", Toast.LENGTH_LONG).show()
        }
        reiniciarRegistro.setOnClickListener {
            nombre.text.clear()
            edad.text.clear()
            registro.text = ""

            Toast.makeText(this, "Formulario Limpiado", Toast.LENGTH_LONG).show()
        }
    }
}