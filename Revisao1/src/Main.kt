import java.time.LocalDate
import java.time.DayOfWeek

open class Animal{
    open fun emitirSom(){
        println("Animal")
    }
}
open class Cachorro : Animal(){
    override fun emitirSom() {
        println("Au au")
    }
}
open class Gato : Animal(){
    override fun emitirSom() {
        println("Miau")
    }
}

open class A{
    var valor: Int = 10
    init{
        inicializar()
    }
    protected open fun inicializar(){
        println("A: $valor")
    }
}
open class B : A(){
    open fun inicializar(x: Int){
        println("B: ${valor - x}")
    }
}
class C(x : Int) : B(){
    init{
        super.inicializar(x)
    }
    override fun inicializar(x: Int){
        println("C: ${valor + x}")
    }
}

fun questao_1(){
    when (LocalDate.now().dayOfWeek) {
        DayOfWeek.MONDAY -> println("Segunda-feira")
        DayOfWeek.TUESDAY -> println("Terça-feira")
        DayOfWeek.WEDNESDAY -> println("Quarta-feira")
        DayOfWeek.THURSDAY -> println("Quinta-feira")
        DayOfWeek.FRIDAY -> println("Sexta-feira")
        DayOfWeek.SATURDAY -> println("Sábado")
        DayOfWeek.SUNDAY -> println("Domingo")
    }
}

fun questao_2(){
    val nomes: List<String?> = listOf("Ana", null, "Carlos", null)
    var resultado = ""

    nomes.forEach{
        val nome = it?.uppercase() ?: "DESCONHECIDO"
        resultado += "$nome "
    }
    val tamanho = resultado.length
    println(resultado)
    println(tamanho)
}

fun main() {
    var numero = 1
    var fator = 10
    var soma = 0

    for (i in 1..10) {
        when {
            numero == fator -> soma *= i
            numero > fator -> soma -= numero + fator
            numero < fator -> soma += numero - fator
        }
        numero++
        fator--
    }
    println(soma)
}

