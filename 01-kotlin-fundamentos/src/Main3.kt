//Funciones
fun main(){
    val nombre = "Adalid Alanoca"
    val resultado = saludar(nombre)
    // println(resultado)

    val areaNumero = 5
    // println(cuadrado(areaNumero))

    // crearUsuario("Juan Perez", 25 , "El Alto")
    // crearUsuario("Maria Mamani")
    // crearUsuario("Edwin Torrez", ciudad = "La Paz")
    // crearUsuario(edad = 22, ciudad = "Cochabamba", nombre = "Abdias Gutierrez")

    // println("¿Es 4 par? ${4.esPar()}")
    // Hola -> Hola!
    // println("Hola Kotlin".agregarExclamacion())
}
// Funciones de extension
fun String.agregarExclamacion(): String = "$this!"
fun Int.esPar() : Boolean = this % 2 == 0




// Funciones con parametros nombrados y valores por defecto
fun crearUsuario(nombre :String, edad :Int = 18, ciudad :String = "Desconocido"){
    println("Nombre: $nombre")
    println("Edad: $edad")
    println("Ciudad: $ciudad")
}

fun saludar(nombre: String):String{
    return "Hola $nombre !!"
}

// funciones de una sola expresion
fun cuadrado(numero :Int) = numero * numero


