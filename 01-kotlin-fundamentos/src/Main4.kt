fun main (){
    // Condicionales When
    var numeroWhen = 12
    when {
        numeroWhen % 2 == 0 -> println("El numero es par $numeroWhen")
        else -> println("El numero no par $numeroWhen")
    }

    var edadWhen = 12
    when {
        (edadWhen >= 1 && edadWhen <= 5)  -> println("Usted es un bebe")
        (edadWhen >= 6 && edadWhen <= 10)  -> println("Usted es un niño")
        (edadWhen >= 11 && edadWhen <= 18)  -> println("Usted es un adolescente")
        (edadWhen >= 19 && edadWhen <= 60)  -> println("Usted es un adulto")
        else -> println("Usted es un adulto mayor")
    }
    return
    // Condicionales if/elseif/else
    var edad = -1
    if(edad >= 1){
        if(edad >=1 && edad <=5){
            println("Usted es un bebe")
        }else if(edad >=6 && edad <=10){
            println("Usted es un niño")
        }
        else if(edad >=11 && edad <=18){
            println("Usted es un adolescente")
        }
        else if(edad >=19 && edad <=60){
            println("Usted es un adulto")
        }else{
            println("Usted es un adulto mayor")
        }
    }else{
        println("Ingrese un numero correcto")
    }




    // Condicionales
    var numero1 = 201
    var numero2 = 501

    var cuentaActiva:Boolean = true

    if((numero1 == numero2) || !cuentaActiva ) {
        println("Numero1 es igual que numero2 y la cuenta esta Activa")
    }else{
        println("Numero1 no es igual que numero2 o la cuenta no esta Activa")
    }

    if(numero1 == numero2){
        println("El numero1 es igual que numero2")
    } else if(numero1 > numero2){
        println("El numero1 es mayor que numero2")
    }else{
        println("El numero2 es mayor que numero1")
    }

    if(numero1 % 2 == 0){
        println("El numero1 es par")
    }else{
        println("El numero1 es impar")
    }
}