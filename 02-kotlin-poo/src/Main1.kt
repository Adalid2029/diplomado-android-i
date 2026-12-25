class CuentaBancaria(val numero: String, val titular:String, var saldo:Double){
    // Metodo que nos permite depositar dinero
    fun depositar(monto:Double){
        saldo += monto
        println("Deposito realizado: $monto Bs")
    }

    // Metodo que nos permite retirar el dinero
    fun retirar(monto:Double){
        if (monto <= saldo){
            saldo -= monto
            println("Retiro realizado: $monto Bs")
        }else{
            println("Saldo insuficiente")
        }

    }

    // Metodo que muestra los datos de la cuenta
    fun mostrarSaldo(){
        println("Cuenta: $numero")
        println("Titular: $titular")
        println("Saldo disponible: $saldo")
        println("##############################")
    }
}
fun main(){
    // Creamos el primero objeto
    val carlos = CuentaBancaria("001", "Carlos", 1000.0)
    carlos.depositar(200.0)
    carlos.retirar(300.0)
    carlos.mostrarSaldo()

    val maria = CuentaBancaria("002", "Maria", 500.0)
    maria.mostrarSaldo()

}