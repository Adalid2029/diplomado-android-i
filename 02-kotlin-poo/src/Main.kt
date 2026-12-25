class Nota(val titulo: String, val contenido: String) {
    fun mostrar() {
        println("${titulo} - ${contenido}")
    }
}
fun main(){
    val nota = Nota("Compras", "Comprar pan")
    nota.mostrar()

    val nota2 = Nota("Compras", "Comprar azucar")
    nota2.mostrar()
}