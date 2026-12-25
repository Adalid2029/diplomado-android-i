open class Vehiculo(val marca:String){
    open fun arrancar(){
        println("$marca esta arrancando")
    }
}


class Automovil(marca:String, val puertas: Int): Vehiculo(marca){
}
class Motocicleta(marca:String, val cc: Int): Vehiculo(marca){
    override fun arrancar(){
        println("$marca esta arrancando pero la motocicleta no esta en marcha")
    }
}

fun main(){
    val auto = Automovil("Nissan", 5)
    val moto = Motocicleta("Honda", 250)

    auto.arrancar()
    moto.arrancar()

    println("Puertas: ${auto.puertas} ")
    println("Cilindrada: ${moto.cc} cc")
}