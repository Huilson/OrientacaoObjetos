fun mostarAlternativas(p : Map<String, Any>): Int {
    println(p["pergunta"])
    val alternativas = p["alternativa"] as Map<Int, String>
    for ((a, b) in alternativas) {
        println("$a - $b")
    }
    println("Escolha uma opção: ")
    return readln().toInt()
}

fun mostarAlternativasLista(p: Map<String, Any>): List<*>? {
    println(p["pergunta"])
    val alternativas = p["alternativa"] as? Map<*, *> ?: return null

    for ((chave, valor) in alternativas) {
        if (valor is List<*>) {
            println("$chave - ${valor.firstOrNull()}")
        }
    }

    print("Escolha uma opção: ")
    val chave = readlnOrNull()?.trim()?.toIntOrNull() ?: return null

    return alternativas[chave] as? List<*>
}

fun main() {
    val personagem: Personagem = Personagem()
    var escolha: Int = -1
    var escolhaLista: List<*> = emptyList<Any?>()
    var alternativas: Map<Int, String>


    println(" ---------- RAÇA ---------- ")
    escolha = mostarAlternativas(perguntaRaca)
    personagem.raca = Raca.entries[escolha - 1]

    println(" ---------- LOCAL DE ORIGEM ---------- ")
    escolhaLista = mostarAlternativasLista(perguntas[0])!!
    val antecedente = escolhaLista.get(2)

    println(antecedente) // Balduriano
    //personagem.antecedente

    println(" ---------- OCUPAÇÃO ---------- ")
    //p = perguntas_origem[opcao - 1]
    //println(p["pergunta"])

    println(" ---------- INFÂNCIA ---------- ")
    perguntas[(1..2).random()]

    println(" ---------- ORDENS E DIVINDADES ---------- ")
    perguntas[(3..4).random()]

    println(" ---------- SIGNO ---------- ")
    perguntas[(5..7).random()]

    println(" ---------- AFINIDADE ---------- ")
    perguntas[(8..10).random()]
}