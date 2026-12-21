package sistema.pagamentos

import java.time.LocalDate

fun pagar(){
    println("Digite o contexto: ")
    val contexto = readln()  //FAZER UM ENUM NO LUGAR DESSA VAL
    println("Digite um valor: ")
    val valor = readln().toBigDecimal() //Precisa validar
    val data = LocalDate.now() //Pega o dia e a hora atual
}