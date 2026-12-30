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
    var escolhaLista: List<*> = emptyList<Any?>()
    var bonus : Atributo = Atributo()
    var pontosClasses : Classe = Classe()
    var extra : String = ""
    var caracteristicaRacial : CaracteristicaRacial = CaracteristicaRacial()

    println("\n\n\n ---------- RAÇA ---------- ")
    escolhaLista = mostarAlternativasLista(perguntaRaca) ?: return
    personagem.raca = escolhaLista.get(0).toString()

    bonus = escolhaLista.getOrNull(1) as? Atributo ?: return
    personagem.atributos += bonus

    extra = escolhaLista.getOrNull(2) as? String ?: return
    personagem.proficiencias += extra

    extra = escolhaLista.getOrNull(3) as? String ?: return
    personagem.proficiencias += extra //Proficiência em Armas

    caracteristicaRacial = escolhaLista.getOrNull(4) as? CaracteristicaRacial ?: return
    personagem.caracteristicaRacial = caracteristicaRacial

    println("\n\n\n ---------- LOCAL DE ORIGEM ---------- ")
    escolhaLista = mostarAlternativasLista(perguntas[0]) ?: return
    personagem.antecedente = escolhaLista.get(2).toString()

    bonus = escolhaLista.getOrNull(1) as? Atributo ?: return
    personagem.atributos += bonus

    pontosClasses = escolhaLista.getOrNull(3) as? Classe ?: return
    personagem.classes += pontosClasses

    println("\n\n\n ---------- OCUPAÇÃO ---------- ")
    when(personagem.antecedente){
        "Fazendeiro"->{
            escolhaLista = mostarAlternativasLista(perguntas_origem[0]) ?: return
        }
        "Balduriano"->{
            escolhaLista = mostarAlternativasLista(perguntas_origem[1]) ?: return
        }
        "Acólito"->{
            escolhaLista = mostarAlternativasLista(perguntas_origem[2]) ?: return
        }
        "Viajante"->{
            escolhaLista = mostarAlternativasLista(perguntas_origem[3]) ?: return
        }
        "Eremita"->{
            escolhaLista = mostarAlternativasLista(perguntas_origem[4]) ?: return
        }
        "Órfão"->{
            escolhaLista = mostarAlternativasLista(perguntas_origem[5]) ?: return
        }
    }
    bonus = escolhaLista.getOrNull(1) as? Atributo ?: return
    personagem.atributos += bonus

    extra = escolhaLista.getOrNull(2) as? String ?: return
    personagem.proficiencias += extra

    pontosClasses = escolhaLista.getOrNull(3) as? Classe ?: return
    personagem.classes += pontosClasses

    println("\n\n\n ---------- INFÂNCIA ---------- ")
    escolhaLista = mostarAlternativasLista(perguntas[(1..2).random()]) ?: return

    extra = escolhaLista.getOrNull(1) as? String ?: return
    personagem.talentos += extra

    pontosClasses = escolhaLista.getOrNull(2) as? Classe ?: return
    personagem.classes += pontosClasses

    println("\n\n\n ---------- ORDENS ---------- ")
    escolhaLista = mostarAlternativasLista(perguntas[(3..4).random()]) ?: return

    extra = escolhaLista.getOrNull(1) as? String ?: return
    personagem.talentos += extra

    pontosClasses = escolhaLista.getOrNull(2) as? Classe ?: return
    personagem.classes += pontosClasses

    println("\n\n\n ---------- SIGNO ---------- ")
    escolhaLista = mostarAlternativasLista(perguntas[(5..7).random()]) ?: return

    bonus = escolhaLista.getOrNull(1) as? Atributo ?: return
    personagem.atributos += bonus

    pontosClasses = escolhaLista.getOrNull(3) as? Classe ?: return
    personagem.classes += pontosClasses

    extra = escolhaLista.getOrNull(2) as? String ?: return
    personagem.proficiencias += extra

    println("\n\n\n ---------- AFINIDADE ---------- ")
    escolhaLista = mostarAlternativasLista(perguntas[(8..10).random()]) ?: return

    bonus = escolhaLista.getOrNull(1) as? Atributo ?: return
    personagem.atributos += bonus

    pontosClasses = escolhaLista.getOrNull(2) as? Classe ?: return
    personagem.classes += pontosClasses

    println("\n\n\n ---------- ASPIRAÇÕES ---------- ")
    escolhaLista = mostarAlternativasLista(perguntas[(11..13).random()]) ?: return

    bonus = escolhaLista.getOrNull(1) as? Atributo ?: return
    personagem.atributos += bonus

    pontosClasses = escolhaLista.getOrNull(2) as? Classe ?: return
    personagem.classes += pontosClasses

    println("\n\n\n ---------- COMPORTAMENTOS ---------- ")
    escolhaLista = mostarAlternativasLista(perguntas[(14..16).random()]) ?: return

    bonus = escolhaLista.getOrNull(1) as? Atributo ?: return
    personagem.atributos += bonus

    pontosClasses = escolhaLista.getOrNull(2) as? Classe ?: return
    personagem.classes += pontosClasses

    println("Ficha concluída!")
    println(personagem.toString())

    val classesEscolhidas = personagem.classes.definirClasses()

    if (classesEscolhidas.size == 1) {
        println("Classe: ${classesEscolhidas[0]}")
    } else if (classesEscolhidas.size == 2) {
        println("Multiclasse: ${classesEscolhidas.joinToString(" e ")}")
    } else {
        println("Nenhuma classe definida.")
    }
}