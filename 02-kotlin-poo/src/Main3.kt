class Cuenta(private var saldo:Double) {
    fun depositar(monto:Double){
        if(monto >0){
            saldo += monto
        }
    }
    fun consultarSaldo():Double{
        return saldo
    }
}
fun main(){
    val cuenta = Cuenta(1000.0)
    cuenta.depositar(500.0)
    println(cuenta.consultarSaldo())
}