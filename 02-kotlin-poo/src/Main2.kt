class Producto(val codigo: Int, val nombre: String, var precio: Double, var stock: Int){
    fun vender(cantidad:Int){
        if(cantidad > 0 && cantidad <= stock){
            stock -= cantidad
            println("Venta realizada ${precio * cantidad} Bs")
        }else{
            println("Cantidad invalida o stock insuficiente")
        }
    }

    fun reponer(cantidad:Int){
        if (cantidad > 0){
            stock += cantidad
            println("Se adiciono $cantidad unidades")
        }
    }

    fun mostrar(){
        println("$codigo - $nombre # Precio: $precio # Stock: $stock")
    }

    fun actualizarPrecio(p:Double){
        if(p > 0){
            precio = p
            println("Se actualizo el precio a: $precio")
        }

    }
}
fun main(){
    val producto1 = Producto(1, "Teclado", 150.0, 10)
    producto1.vender(10)
    producto1.reponer(5)
    producto1.actualizarPrecio(140.0)
    producto1.vender(2)
    producto1.mostrar()

    val producto2 = Producto(2, "Mouse", 80.0, 20)
}