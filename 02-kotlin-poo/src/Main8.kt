import kotlinx.coroutines.*
fun main() = runBlocking {
    launch {
        Thread.sleep(3000)
        println("Perfil cargado")
    }
    launch {
        Thread.sleep(1000)
        println("Productos cargados")
    }
    launch {
        Thread.sleep(2000)
        println("Notificaciones cargadas")
    }

    println("Cargando aplicacion")

}