package sistema.caixa_da_agua

import enumeradores.Cor
import enumeradores.Material
import produto.CaixaDaAgua
import repositorio.CRUDCaixaDaAgua

fun cadastrarNovaCaixa(){
    println("Digite a marca: ")
    val marca = readln()

    println("Digite a modelo: ")
    val modelo = readln()

    println("Digite a largura: ")
    val largura = readln().toDouble()
    println("Digite a altura: ")
    val altura = readln().toDouble()
    println("Digite a profundidade: ")
    val profundidade = readln().toDouble()
    //A dimensão é a combinação das 3 variáveis acima
    val dimensao = mutableListOf<Double>(largura, altura, profundidade)

    println("Escolha a cor: ")
    Cor.entries.forEach { cor ->
        println("${cor.ordinal} - ${cor.name.replace("_"," ")}")
    }
    println("Numero da cor: ")
    val cor = readln().toInt()

    println("Escolha a material: ")
    Material.entries.forEach { material ->
        println("${material.ordinal} - ${material.name.replace("_"," ")}")
    }
    println("Numero do material: ")
    val material = readln().toInt()

    println("Escolha o formato: ")
    val formato = readln()

    println("Qual é o preço: ")
    val preco = readln().toBigDecimal()

    println(dimensao)
    val conexao = CRUDCaixaDaAgua()//Cria a variável de conexão com o banco
    conexao.salvar( //chama a função para salvar no banco
        CaixaDaAgua(
            marca = marca,
            modelo = modelo,
            dimensao = dimensao,
            cor = Cor.entries[cor],
            material = Material.entries[material],
            formato = formato,
            preco = preco
        )
    )
}