interface Encendible{
    fun encender()
    fun apagar()
}

class Impresora: Encendible{
    override fun encender(){
        println("Impresora encendida")
    }

    override fun apagar(){
        println("Impresora apagada")
    }
}

class Escaner: Encendible{
    override fun encender(){
        println("Escaner encendida")
    }
    override fun apagar(){
        println("Impresora apagada")
    }
}
fun main(){
    val impresora = Impresora()
    val escaner = Escaner()

    impresora.encender()
    escaner.encender()
    impresora.apagar()

}