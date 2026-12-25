package com.upea.tresenraya

import android.os.Bundle
import android.os.PersistableBundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(){
    lateinit var botones: Array<Button>
    lateinit var indicadorJugadorActual: TextView
    lateinit var btnReiniciarJuego : Button
    lateinit var tablero : Array<Array<String>>
    var jugadorActual = 1
    var valorJugador1 = "X"
    var valorJugador2 = "O"

    val columnasTablero = 3
    val filasTablero = 3


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        indicadorJugadorActual = findViewById<TextView>(R.id.indicador_jugador_actual)
        btnReiniciarJuego = findViewById<Button>(R.id.reiniciar_juego)
        tablero = Array(filasTablero){ Array(columnasTablero){""} }

        botones = arrayOf(
            findViewById(R.id.boton1),
            findViewById(R.id.boton2),
            findViewById(R.id.boton3),
            findViewById(R.id.boton4),
            findViewById(R.id.boton5),
            findViewById(R.id.boton6),
            findViewById(R.id.boton7),
            findViewById(R.id.boton8),
            findViewById(R.id.boton9),
        )

        for(i in botones.indices){
            val fila = i / filasTablero
            val columna = i % columnasTablero

            botones[i].setOnClickListener {
                Log.d("CLIC", "Hiciste un clic en $fila, $columna")
                turnos(fila, columna, botones[i])

            }
        }
        empezarJuego()

    }
    private fun empezarJuego(){
        for (x in 0 until filasTablero){
            for (y in 0 until filasTablero){
                tablero[x][y] = " "
            }
        }
    }
    private fun turnos(fila:Int, columna:Int, boton: Button){
        if(boton.text ==""){
            if(jugadorActual == 1){
                boton.setText(valorJugador1)
                indicadorJugadorActual.setText("Turno del Jugador 2")
                jugadorActual = 2
                tablero[fila][columna] = valorJugador1
            }else{
                boton.setText(valorJugador2)
                indicadorJugadorActual.setText("Turno del Jugador 1")
                jugadorActual = 1
                tablero[fila][columna] = valorJugador2
            }
            comprobarVictoria()
            reiniciarJuego()
        }

    }

    private fun reiniciarJuego() {
        btnReiniciarJuego.setOnClickListener {
            empezarJuego()
            for (boton in botones){
                boton.setText("")
            }
            btnReiniciarJuego.visibility = Button.INVISIBLE
            habilitarDeshabilitarBotones(true)
        }
    }

    private fun comprobarVictoria() {
        if(verificarVictoriaHorizontal() || verificarVictoriaVertical() ||  verificarVictoriaDiagonal() ){
            if(jugadorActual ==1){
                indicadorJugadorActual.text = "El Jugador 1 ha ganado"
            }else{
                indicadorJugadorActual.text = "El Jugador 2 ha ganado"
            }
            btnReiniciarJuego.visibility = Button.VISIBLE
            habilitarDeshabilitarBotones(false)
        }
    }

    private fun habilitarDeshabilitarBotones(activoInactivo: Boolean) {
        for(i in botones.indices){
            botones[i].isEnabled = activoInactivo
        }
    }

    private fun verificarVictoriaDiagonal(): Boolean {
        return((tablero[0][0] == tablero[1][1] && tablero[0][0] == tablero[2][2] && tablero[0][0] != " ")||
                (tablero[0][2] == tablero[1][1] && tablero[0][2] == tablero[2][0] && tablero[0][2] != " "))
    }

    private fun verificarVictoriaHorizontal(): Boolean {
        for(i in 0 until filasTablero){
            if(tablero[i][0] == tablero[i][1] && tablero[i][0] == tablero[i][2] && tablero[i][0] != " "){
                return true
            }

        }
        return false
    }

    private fun verificarVictoriaVertical(): Boolean {
        for(i in 0 until columnasTablero){
            if(tablero[0][i] == tablero[1][i] && tablero[0][i] == tablero[2][i] && tablero[0][i] != " "){
                return true
            }

        }
        return false
    }
}