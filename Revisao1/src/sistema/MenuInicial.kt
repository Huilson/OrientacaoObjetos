package sistema

import sistema.caixa_da_agua.cadastrarNovaCaixa
import sistema.caixa_da_agua.listarCaixa
import sistema.caixa_da_agua.editarCaixa
import sistema.caixa_da_agua.excluirCaixa

fun menuInicial() {
    do {
        println("0 - SAIR")
        println("1 - CADASTRAR CAIXA DE ÁGUA")
        println("2 - EDITAR CAIXA DE ÁGUA")
        println("3 - LISTAR CAIXA DE ÁGUA")
        println("4 - EXCLUIR CAIXA DE ÁGUA")
        //SE FOR UM VALOR NUMÉRICO VÁLIDO
        //Será convertido, senão será nulo
        //Porém, valores nulos com o Elvis Operator
        //Tem um valor padrão
        val op : Int = readln().toIntOrNull() ?: 10

        when (op) {
            1 -> cadastrarNovaCaixa()
            2 -> editarCaixa()
            3 -> listarCaixa()
            4 -> excluirCaixa()
            0 -> {
                println("Adeus amigo")
                break
            }
            else -> println("Opção inválida!")
        }//FIM DO WHEN

    } while (true) // FIM DO DO-WHILE
}//FIM DA FUNÇÃO