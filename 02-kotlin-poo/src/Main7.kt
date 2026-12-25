import kotlinx.coroutines.*
fun main() = runBlocking {
    println("1. Inicio del programa")

    launch {
        println("3. Descargando informacion")
        Thread.sleep(3000)
        println("4. Descarga completada")
    }

    println("2. Continuando con las demas tareas")

}