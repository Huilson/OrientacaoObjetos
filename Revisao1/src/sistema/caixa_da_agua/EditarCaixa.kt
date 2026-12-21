package sistema.caixa_da_agua

import enumeradores.Cor
import enumeradores.Material
import produto.CaixaDaAgua
import repositorio.CRUDCaixaDaAgua

fun editarCaixa() {
    val CRUDCaixaDaAgua = CRUDCaixaDaAgua()
    CRUDCaixaDaAgua.listar()

    //Aqui é só um exemplo de um item
    //Depois faça de todos
    println("Digite uma caixa que deseja alterar: ")
    val id = readln().toInt()

    println("Digite a NOVA marca")
    val marca = readln()
    println("Digite o NOVO modelo")
    val modelo = readln()
    println("Digite o NOVO formato")
    val formato = readln()
    println("Digite o NOVA dimensão")
    println("Digite o NOVA largura")
    val largura = readln().toDouble()
    println("Digite o NOVA profundidade")
    val profundidade = readln().toDouble()
    println("Digite o NOVA altura")
    val altura = readln().toDouble()
    val dimensao = mutableListOf(largura, altura, profundidade)

    println("Escolha a cor: ")
    Cor.entries.forEach { cor ->
        println("${cor.ordinal} - ${cor.name.replace("_", " ")}")
    }
    println("Numero da cor NOVA: ")
    val cor = readln().toInt()

    println("Escolha a material: ")
    Material.entries.forEach { material ->
        println("${material.ordinal} - ${material.name.replace("_", " ")}")
    }
    println("Numero do material NOVO: ")
    val material = readln().toInt()

    println("Digite o NOVO preço: ")
    val preco = readln().toBigDecimal()

    CRUDCaixaDaAgua.editar(
        CaixaDaAgua(
            marca = marca,
            modelo = modelo,
            formato = formato,
            dimensao = dimensao,
            preco = preco,
            cor = Cor.entries[cor],
            material = Material.entries[material]
        ),
        id
    )

}