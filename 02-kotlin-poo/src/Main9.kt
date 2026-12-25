import kotlinx.coroutines.*

suspend fun obtenerUsuario(): String{
    delay(8000)
    return "Carlos"
}

suspend fun obtenerPromociones(): String{
    delay(1000)
    return "30% de descuento en tu primer pedido"
}

suspend fun obtenerRestaurantes(): List<String>{
    delay(5000)
    return listOf("Pollos KFC", "Burger King", "Pollos Copacabana", "Pollos Pampeño")
}


fun main() = runBlocking {
    println("Iniciando aplicacion")

    val usuario = async { obtenerUsuario() }
    val restaurantes = async { obtenerRestaurantes() }
    val promociones = async { obtenerPromociones() }

    println("Cargando pantalla principal...")

    println("Bienvenido, ${usuario.await()}")
    println("Restaurantes: ${restaurantes.await()}")
    println("Promocion: ${promociones.await()}")

    println("Aplicacion lista para utilizar")
}