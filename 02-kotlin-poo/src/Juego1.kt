class Ahorcado(private val palabra: String) {

    private var intentos = 6
    private val letras = mutableListOf<Char>()

    fun mostrar() {
        val resultado = palabra.map {
            if (it in letras) it else '_'
        }

        println("\nPalabra: ${resultado.joinToString(" ")}")
        println("Intentos restantes: $intentos")
    }

    fun jugar(letra: Char) {
        if (letra in letras) {
            println("Ya utilizaste esa letra")
            return
        }

        letras.add(letra)

        if (letra in palabra) {
            println("¡Correcto!")
        } else {
            intentos--
            println("¡Incorrecto!")
        }
    }

    fun gano(): Boolean {
        return palabra.all { it in letras }
    }

    fun terminado(): Boolean {
        return gano() || intentos == 0
    }
}

fun main() {
    val palabras = listOf("kotlin", "android", "variable", "objeto")
    val palabra = palabras.random()
    val juego = Ahorcado(palabra)

    println("===== JUEGO DEL AHORCADO =====")

    while (!juego.terminado()) {
        juego.mostrar()

        print("Ingresa una letra: ")
        val entrada = readlnOrNull()?.trim()?.lowercase() ?: return

        if (entrada.length == 1 && entrada[0].isLetter()) {
            juego.jugar(entrada[0])
        } else {
            println("Ingresa una sola letra")
        }
    }

    if (juego.gano()) {
        println("¡Ganaste! La palabra era $palabra")
    } else {
        println("¡Perdiste! La palabra era $palabra")
    }
}