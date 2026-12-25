fun main(){
    val nota = Nota("Compras", "Comprar pan")
    nota.mostrar()

    nota.contenido = "Comprar leche"
    nota.mostrar()

    nota.titulo = "Recordatorio"
    nota.contenido = "Salir a las 12:00 de la oficina"
    nota.mostrar()
}
class Nota(var titulo:String, var contenido:String){
    fun mostrar(){
        println("$titulo: $contenido")
    }
}