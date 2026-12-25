fun main(){
    // While

    var numero = 1
    while(numero <= 20){
        if(numero == 15){
            break
        }
        println("El valor de numero es $numero")
        numero++
    }


    var contador = 30
    while(contador >= 1){
        // contador = contador + 1
        println("El valor de contador es $contador")
        // contador = contador - 3
        contador -= 3
    }





    for(i in 10 downTo 0 step 2){
        when {
            i % 2 == 0 -> println("$i es un numero es par")
            else -> println("$i es numero impar")
        }

    }

    //Bucles for
    for(i in 1 .. 10){
        if(i < 10){
            print("$i,")
        }else{
            print("$i")
        }

    }


}